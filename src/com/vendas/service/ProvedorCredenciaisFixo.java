package com.vendas.service;

/**
 * Implementação de ProvedorCredenciais equivalente ao comportamento
 * original do sistema desktop (login "admin" / senha "123"),
 * mantida apenas para preservar o comportamento de demonstração.
 * Uma implementação baseada em UsuarioRepository poderia substituir
 * esta classe sem qualquer alteração em AutenticacaoService.
 */
public class ProvedorCredenciaisFixo implements ProvedorCredenciais {

    private static final String LOGIN_PADRAO = "admin";
    private static final String SENHA_PADRAO = "123";

    @Override
    public boolean credenciaisValidas(String login, String senha) {
        return LOGIN_PADRAO.equals(login) && SENHA_PADRAO.equals(senha);
    }
}
