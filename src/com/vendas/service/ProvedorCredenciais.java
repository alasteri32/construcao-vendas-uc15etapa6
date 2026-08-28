package com.vendas.service;

/**
 * Abstrai de onde vêm as credenciais válidas para login.
 *
 * Aplicação do Open/Closed Principle: no projeto desktop, o usuário e
 * a senha ("admin"/"123") estavam escritos diretamente dentro do
 * "if" de Login.btnEntrarActionPerformed. Qualquer mudança na forma
 * de autenticar (trocar a senha, consultar um banco de usuários,
 * futuramente validar contra uma API) exigiria editar a tela.
 *
 * Com esta interface, AutenticacaoService está fechado para
 * modificação, mas aberto para extensão: basta fornecer uma nova
 * implementação de ProvedorCredenciais (fixo, baseado em banco,
 * baseado em um serviço externo, etc.) sem tocar em AutenticacaoService.
 */
public interface ProvedorCredenciais {

    boolean credenciaisValidas(String login, String senha);
}
