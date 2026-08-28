package com.vendas.repository.jdbc;

import com.vendas.exception.PersistenciaException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Fábrica (padrão Factory Method) responsável apenas por abrir
 * conexões com o banco de dados MySQL.
 *
 * Diferença em relação à classe "Conexao" original: em vez de
 * capturar a exceção e devolver "null" silenciosamente (o que
 * empurrava um possível NullPointerException para quem chamasse
 * conectar() sem perceber o erro), agora a falha de conexão é
 * sinalizada de forma explícita através de PersistenciaException,
 * seguindo o princípio de "fail fast".
 */
public final class ConexaoFactory {

    private static final String URL = "jdbc:mysql://localhost:3306/loja_construcao";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    private ConexaoFactory() {
    }

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            throw new PersistenciaException("Não foi possível conectar ao banco de dados", e);
        }
    }
}
