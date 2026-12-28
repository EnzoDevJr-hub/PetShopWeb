package br.com.petshop.service;

import java.util.regex.Pattern;

/** Regras de validação de entrada, mesmas do front-end. */
final class Validacao {
    private static final Pattern TELEFONE = Pattern.compile("^\\(?\\d{2}\\)?\\s?9?\\d{4}-?\\d{4}$");

    private Validacao() { }

    static String nome(String valor, String campo) {
        if (valor == null || valor.trim().length() < 2) {
            throw new IllegalArgumentException(campo + " deve ter pelo menos 2 letras");
        }
        return valor.trim();
    }

    static String telefone(String valor) {
        if (valor == null || !TELEFONE.matcher(valor.trim()).matches()) {
            throw new IllegalArgumentException("Telefone inválido. Ex.: (13) 99999-0000");
        }
        return valor.trim();
    }
}
