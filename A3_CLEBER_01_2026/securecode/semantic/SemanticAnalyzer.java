package com.securecode.semantic;

public class SemanticAnalyzer {

    public void validar(
            String prioridade,
            String acao) {

        if(prioridade.equals("BAIXA")
                && acao.equals("REJEITAR")) {

            throw new RuntimeException(
                    "Erro Semântico: "
                    + "Prioridade BAIXA não pode utilizar REJEITAR."
            );
        }
    }
}