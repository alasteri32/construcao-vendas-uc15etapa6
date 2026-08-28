package com.vendas.model;

/**
 * Representa um item (produto + quantidade) dentro de uma venda.
 * Mantém apenas o cálculo trivial de subtotal, que é uma regra
 * intrínseca ao próprio item e não depende de nenhuma outra
 * camada (por isso permanece na entidade, e não no service).
 */
public class ItemVenda {

    private final Produto produto;
    private final int quantidade;

    public ItemVenda(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public double getSubtotal() {
        return produto.getPreco() * quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
