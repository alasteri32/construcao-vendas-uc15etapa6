package com.vendas.service;

import com.vendas.exception.ValidacaoException;

/**
 * Regra de autenticação extraída de Etapa1UC15.view.Login. A tela
 * original lia usuário/senha dos campos Swing e comparava com um
 * literal fixo dentro do próprio método de evento, misturando UI e
 * regra de acesso. Aqui a regra vive isolada e testável, dependendo
 * apenas da abstração ProvedorCredenciais (DIP).
 */
public class AutenticacaoService {

    private final ProvedorCredenciais provedorCredenciais;

    public AutenticacaoService(ProvedorCredenciais provedorCredenciais) {
        this.provedorCredenciais = provedorCredenciais;
    }

    public void autenticar(String login, String senha) throws ValidacaoException {
        if (!provedorCredenciais.credenciaisValidas(login, senha)) {
            throw new ValidacaoException("Usuário ou senha incorretos!");
        }
    }
}
