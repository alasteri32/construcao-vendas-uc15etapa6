package com.vendas.exception;

/**
 * Exceção lançada quando ocorre um problema de acesso a dados
 * (conexão com o banco, erro de SQL, etc.). Encapsula a exceção
 * técnica original (SQLException) para que as camadas de serviço e
 * de interface não precisem conhecer detalhes de JDBC — apenas
 * "algo falhou ao salvar/consultar dados".
 */
public class PersistenciaException extends RuntimeException {

    public PersistenciaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
