package com.vendas.model;

/**
 * Entidade de domínio Produto.
 *
 * SRP: apenas guarda o estado de um produto. As regras de estoque
 * (dar baixa, verificar disponibilidade) ficam no ProdutoService,
 * evitando que a entidade acumule responsabilidades de negócio e
 * de persistência ao mesmo tempo, como ocorria no projeto desktop
 * (onde CadastroProdutos mantinha sua própria lista em memória,
 * dessincronizada do banco de dados usado por ProdutoDao/Estoque).
 */
public class Produto {

    private int id;
    private String nome;
    private String categoria;
    private double preco;
    private int quantidade;

    public Produto(int id, String nome, String categoria, double preco, int quantidade) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return "Produto{id=" + id + ", nome='" + nome + "', preco=" + preco
                + ", quantidade=" + quantidade + "}";
    }
}
