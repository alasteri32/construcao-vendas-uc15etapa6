package com.vendas.util;

/**
 * Responsável exclusivamente por validar e formatar CPF (SRP).
 *
 * Bug corrigido: no projeto desktop, Cliente.validarCpf(String cpf)
 * chamava formatarCpf(cpf) e, independentemente do resultado, sempre
 * "return false" — ou seja, a validação nunca aprovava um CPF e,
 * como não era chamada em lugar nenhum, o cadastro seguia adiante
 * mesmo com um CPF de 11 caracteres quaisquer (o único controle real
 * era "cpf.length() != 11" na tela de cadastro). Aqui a validação é
 * implementada de fato, incluindo o cálculo dos dígitos verificadores.
 */
public final class CpfValidator {

    private CpfValidator() {
        // classe utilitária: não deve ser instanciada
    }

    /**
     * Remove caracteres não numéricos (pontos, traço) do CPF.
     */
    public static String apenasNumeros(String cpf) {
        if (cpf == null) {
            return "";
        }
        return cpf.replaceAll("\\D", "");
    }

    /**
     * Valida um CPF verificando tamanho, dígitos repetidos e os dois
     * dígitos verificadores, conforme o algoritmo oficial da Receita
     * Federal.
     */
    public static boolean isValido(String cpf) {
        String numeros = apenasNumeros(cpf);

        if (numeros.length() != 11) {
            return false;
        }
        if (numeros.chars().distinct().count() == 1) {
            // todos os dígitos iguais (ex.: 111.111.111-11) não é válido
            return false;
        }

        int[] digitos = numeros.chars().map(c -> c - '0').toArray();

        int primeiroDigito = calcularDigitoVerificador(digitos, 9);
        if (primeiroDigito != digitos[9]) {
            return false;
        }

        int segundoDigito = calcularDigitoVerificador(digitos, 10);
        return segundoDigito == digitos[10];
    }

    private static int calcularDigitoVerificador(int[] digitos, int quantidade) {
        int soma = 0;
        int peso = quantidade + 1;
        for (int i = 0; i < quantidade; i++) {
            soma += digitos[i] * peso;
            peso--;
        }
        int resto = soma % 11;
        return (resto < 2) ? 0 : 11 - resto;
    }
}
