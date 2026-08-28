package com.vendas.app;

import com.vendas.exception.ValidacaoException;
import com.vendas.model.Cliente;
import com.vendas.model.ItemVenda;
import com.vendas.model.Produto;
import com.vendas.model.Venda;
import com.vendas.repository.ClienteRepository;
import com.vendas.repository.ProdutoRepository;
import com.vendas.repository.memory.ClienteRepositoryMemoria;
import com.vendas.repository.memory.ProdutoRepositoryMemoria;
import com.vendas.service.AutenticacaoService;
import com.vendas.service.ClienteService;
import com.vendas.service.ProdutoService;
import com.vendas.service.ProvedorCredenciaisFixo;
import com.vendas.service.VendaService;
import com.vendas.util.CpfValidator;

/**
 * Bateria de testes manuais (sem framework de teste) que comprova que
 * a lógica de negócio extraída das telas Swing continua funcionando
 * corretamente de forma isolada, independente de qualquer interface
 * gráfica.
 *
 * Usa as implementações em memória dos repositórios (LSP) para que
 * os testes rodem em qualquer máquina, sem depender de um MySQL
 * configurado. Basta trocar ClienteRepositoryMemoria/ProdutoRepositoryMemoria
 * por ClienteRepositoryJdbc/ProdutoRepositoryJdbc para rodar contra o
 * banco real "loja_construcao", sem alterar nenhuma linha dos services.
 */
public class Main {

    private static int totalTestes = 0;
    private static int testesOk = 0;

    public static void main(String[] args) {

        System.out.println("=== Testes do sistema de vendas (camada de negócio) ===\n");

        testeCpfValidator();
        testeCadastroDeCliente();
        testeCadastroDeProduto();
        testeFluxoDeVenda();
        testeAutenticacao();

        System.out.println("\n=== Resultado: " + testesOk + "/" + totalTestes + " testes passaram ===");
    }

    private static void verificar(String descricao, boolean condicao) {
        totalTestes++;
        if (condicao) {
            testesOk++;
            System.out.println("[OK]   " + descricao);
        } else {
            System.out.println("[FALHOU] " + descricao);
        }
    }

    private static void testeCpfValidator() {
        System.out.println("-- CpfValidator --");
        verificar("CPF válido é aceito (111.444.777-35)", CpfValidator.isValido("111.444.777-35"));
        verificar("CPF com todos os dígitos iguais é rejeitado", !CpfValidator.isValido("111.111.111-11"));
        verificar("CPF com tamanho errado é rejeitado", !CpfValidator.isValido("123"));
        verificar("CPF nulo é rejeitado", !CpfValidator.isValido(null));
        System.out.println();
    }

    private static void testeCadastroDeCliente() {
        System.out.println("-- ClienteService --");
        ClienteRepository clienteRepository = new ClienteRepositoryMemoria();
        ClienteService clienteService = new ClienteService(clienteRepository);

        try {
            Cliente cliente = clienteService.cadastrar(
                    "João Silva", "111.444.777-35", "11999999999", "Rua A, 123");
            verificar("Cliente válido é cadastrado com id gerado", cliente.getId() > 0);
            verificar("Cliente cadastrado aparece na listagem",
                    clienteService.listarTodos().size() == 1);
        } catch (ValidacaoException e) {
            verificar("Cliente válido não deveria lançar exceção (" + e.getMessage() + ")", false);
        }

        try {
            clienteService.cadastrar("Maria", "cpf-invalido", "11988887777", "Rua B");
            verificar("CPF inválido deveria ter sido rejeitado", false);
        } catch (ValidacaoException e) {
            verificar("CPF inválido é rejeitado com ValidacaoException", true);
        }
        System.out.println();
    }

    private static void testeCadastroDeProduto() {
        System.out.println("-- ProdutoService --");
        ProdutoRepository produtoRepository = new ProdutoRepositoryMemoria();
        ProdutoService produtoService = new ProdutoService(produtoRepository);

        try {
            Produto cimento = produtoService.cadastrar("Cimento", "Construção", 10, 45.0);
            verificar("Produto válido é cadastrado com id gerado", cimento.getId() > 0);
        } catch (ValidacaoException e) {
            verificar("Produto válido não deveria lançar exceção (" + e.getMessage() + ")", false);
        }

        try {
            produtoService.cadastrar("Tijolo", "Construção", -5, 2.5);
            verificar("Quantidade negativa deveria ter sido rejeitada", false);
        } catch (ValidacaoException e) {
            verificar("Quantidade negativa é rejeitada com ValidacaoException", true);
        }
        System.out.println();
    }

    private static void testeFluxoDeVenda() {
        System.out.println("-- VendaService (fluxo completo de uma venda) --");

        ProdutoRepository produtoRepository = new ProdutoRepositoryMemoria();
        ProdutoService produtoService = new ProdutoService(produtoRepository);
        ClienteRepository clienteRepository = new ClienteRepositoryMemoria();
        ClienteService clienteService = new ClienteService(clienteRepository);
        VendaService vendaService = new VendaService(produtoRepository);

        try {
            produtoService.cadastrar("Cimento", "Construção", 10, 45.0);
            produtoService.cadastrar("Tijolo", "Construção", 100, 2.5);
            Cliente cliente = clienteService.cadastrar(
                    "João Silva", "111.444.777-35", "11999999999", "Rua A, 123");

            ItemVenda item1 = vendaService.adicionarAoCarrinho("Cimento", 2);
            ItemVenda item2 = vendaService.adicionarAoCarrinho("Tijolo", 20);

            verificar("Itens adicionados ao carrinho corretamente",
                    vendaService.getCarrinho().size() == 2);

            double totalEsperado = item1.getSubtotal() + item2.getSubtotal();
            verificar("Total do carrinho é calculado corretamente (" + totalEsperado + ")",
                    vendaService.calcularTotalCarrinho() == totalEsperado);

            Venda venda = vendaService.finalizarVenda(1, "26/08/2026", cliente);
            System.out.println(venda.resumo());

            Produto cimentoAtualizado = produtoService.buscarPorNome("Cimento");
            verificar("Estoque de cimento foi debitado (10 - 2 = 8)",
                    cimentoAtualizado.getQuantidade() == 8);

            Produto tijoloAtualizado = produtoService.buscarPorNome("Tijolo");
            verificar("Estoque de tijolo foi debitado (100 - 20 = 80)",
                    tijoloAtualizado.getQuantidade() == 80);

        } catch (ValidacaoException e) {
            verificar("Fluxo de venda válido não deveria lançar exceção (" + e.getMessage() + ")", false);
        }

        try {
            vendaService.adicionarAoCarrinho("Cimento", 999999);
            verificar("Quantidade maior que o estoque deveria ter sido rejeitada", false);
        } catch (ValidacaoException e) {
            verificar("Estoque insuficiente é rejeitado com ValidacaoException", true);
        }

        try {
            VendaService vendaVazia = new VendaService(produtoRepository);
            vendaVazia.finalizarVenda(2, "26/08/2026",
                    new Cliente(1, "Cliente Teste", "111.444.777-35", "11999999999", "Rua X"));
            verificar("Carrinho vazio deveria ter sido rejeitado ao finalizar", false);
        } catch (ValidacaoException e) {
            verificar("Carrinho vazio é rejeitado ao finalizar a venda", true);
        }
        System.out.println();
    }

    private static void testeAutenticacao() {
        System.out.println("-- AutenticacaoService --");
        AutenticacaoService autenticacaoService = new AutenticacaoService(new ProvedorCredenciaisFixo());

        try {
            autenticacaoService.autenticar("admin", "123");
            verificar("Login com credenciais corretas é aceito", true);
        } catch (ValidacaoException e) {
            verificar("Login correto não deveria lançar exceção", false);
        }

        try {
            autenticacaoService.autenticar("admin", "senha-errada");
            verificar("Login com senha incorreta deveria ter sido rejeitado", false);
        } catch (ValidacaoException e) {
            verificar("Login com senha incorreta é rejeitado", true);
        }
        System.out.println();
    }
}
