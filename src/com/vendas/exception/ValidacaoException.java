package com.vendas.exception;

/**
 * Exceção lançada quando uma regra de negócio (validação de dados de
 * entrada) é violada, por exemplo CPF inválido, estoque insuficiente
 * ou carrinho vazio.
 *
 * No projeto desktop original essas situações eram tratadas de forma
 * inconsistente: às vezes com "if" + JOptionPane direto na View,
 * às vezes engolindo a exceção com "catch(Exception e)" genérico e
 * imprimindo no console. Centralizar essas condições em uma exceção
 * de negócio específica permite que qualquer interface (Swing, Web,
 * teste automatizado) capture o mesmo tipo de erro e decida como
 * exibi-lo, sem duplicar a regra em cada tela.
 */
public class ValidacaoException extends Exception {

    public ValidacaoException(String mensagem) {
        super(mensagem);
    }
}
