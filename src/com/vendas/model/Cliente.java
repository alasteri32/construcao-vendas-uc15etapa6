package com.vendas.model;

/**
 * Entidade de domínio Cliente.
 *
 * Responsabilidade única (SRP): representar os dados de um cliente.
 * Não contém mais lógica de validação de CPF (isso foi extraído para
 * {@link com.vendas.util.CpfValidator}) nem lógica de persistência
 * (extraída para {@link com.vendas.repository.ClienteRepository}).
 *
 * Correção de bug herdado do projeto desktop: no código original
 * (CadastroCliente.btnCadastraClienteActionPerformed) o objeto era
 * criado como "new Cliente(0, cpf, nome, endereco, telefone)", mas o
 * construtor esperava (id, nome, cpf, telefone, endereco). Ou seja,
 * nome e cpf, e telefone e endereco, eram trocados entre si na hora
 * de salvar. Aqui o construtor foi mantido com nomes de parâmetros
 * claros e a camada de serviço passa os argumentos na ordem correta.
 */
public class Cliente {

    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String endereco;

    public Cliente(int id, String nome, String cpf, String telefone, String endereco) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nome='" + nome + "', cpf='" + cpf + "'}";
    }
}
