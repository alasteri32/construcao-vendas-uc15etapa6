package com.vendas.repository;

import com.vendas.model.Produto;
import java.util.List;

/**
 * Abstração de persistência de Produto (DIP). Interface enxuta e
 * coesa (ISP): contém apenas as operações que realmente fazem
 * sentido para Produto, em vez de um único "DAO genérico" que
 * misturasse operações de várias entidades diferentes.
 */
public interface ProdutoRepository {

    Produto salvar(Produto produto);

    List<Produto> listarTodos();

    Produto buscarPorNome(String nome);

    void atualizarQuantidade(String nome, int novaQuantidade);
}
