package com.vendas.repository;

import com.vendas.model.Cliente;
import java.util.List;

/**
 * Abstração de persistência de Cliente (Dependency Inversion Principle):
 * a camada de serviço depende desta interface, não de uma implementação
 * concreta (JDBC, memória, etc). Isso permite trocar o mecanismo de
 * persistência — por exemplo, para adaptar o projeto a uma API web —
 * sem alterar nenhuma regra de negócio.
 */
public interface ClienteRepository {

    Cliente salvar(Cliente cliente);

    List<Cliente> listarTodos();

    Cliente buscarPorNome(String nome);

    void atualizar(Cliente cliente);

    void excluir(int id);
}
