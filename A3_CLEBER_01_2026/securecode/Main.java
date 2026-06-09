package com.securecode;

import com.securecode.lexer.Lexer;
import com.securecode.lexer.Token;
import com.securecode.parser.Parser;

import java.util.List;

public class Main {

    private static void executarTeste(String nomeTeste, String codigo) {

        System.out.println("\n=================================");
        System.out.println(nomeTeste);
        System.out.println("=================================");

        try {

            Lexer lexer = new Lexer(codigo);
            List<Token> tokens = lexer.tokenize();

            System.out.println(
                    "\nTotal de tokens gerados: "
                            + tokens.size()
            );

            Parser parser = new Parser(tokens);
            parser.parse();

        } catch (RuntimeException e) {

            System.out.println(
                    "\nFALHA NA ANALISE:"
            );

            System.out.println(
                    e.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        String teste1 = """
            AUDITORIA SISTEMA_FINANCEIRO
            
            DEFINIR
            
            REGRA ADMIN_ACCESS
            NIVEL CRITICA
            SE USER_ROLE EQUALS "ADMIN"
            ACAO REJEITAR;
            
            EXECUTAR
            FIM
            """;

        String teste2 = """
            AUDITORIA SISTEMA_FINANCEIRO
            
            DEFINIR
            
            REGRA ADMIN_ACCESS
            NIVEL CRITICA
            SE USER_ROLE EQUALS "ADMIN"
            ACAO REJEITAR;
            
            EXECUTAR
            """;

        String teste3 = """
            AUDITORIA SISTEMA_FINANCEIRO
            
            DEFINIR
            
            EXECUTAR
            FIM
            """;

        String teste4 = """
            AUDITORIA SISTEMA_FINANCEIRO
            
            DEFINIR
            
            REGRA ADMIN_ACCESS
            NIVEL CRITICA
            SE USER_ROLE EQUALS "ADMIN";
            
            EXECUTAR
            FIM
            """;

        String teste5 = """
            AUDITORIA SISTEMA_FINANCEIRO
            
            DEFINIR
            
            REGRA ADMIN_ACCESS
            SE USER_ROLE EQUALS "ADMIN"
            ACAO REJEITAR;
            
            EXECUTAR
            FIM
            """;

        String teste6 = """
            SISTEMA_FINANCEIRO
            
            DEFINIR
            
            REGRA ADMIN_ACCESS
            NIVEL CRITICA
            SE USER_ROLE EQUALS "ADMIN"
            ACAO REJEITAR;
            
            EXECUTAR
            FIM
            """;

        String teste7 = """
            AUDITORIA
            
            DEFINIR
            
            REGRA ADMIN_ACCESS
            NIVEL CRITICA
            SE USER_ROLE EQUALS "ADMIN"
            ACAO REJEITAR;
            
            EXECUTAR
            FIM
            """;

        String teste8 = """
            AUDITORIA SISTEMA_FINANCEIRO
            
            REGRA ADMIN_ACCESS
            NIVEL CRITICA
            SE USER_ROLE EQUALS "ADMIN"
            ACAO REJEITAR;
            
            EXECUTAR
            FIM
            """;

        String teste9 = """
            AUDITORIA SISTEMA_FINANCEIRO
            
            DEFINIR
            
            REGRA ADMIN_ACCESS
            NIVEL CRITICA
            SE USER_ROLE EQUALS "ADMIN"
            ACAO REJEITAR
            
            EXECUTAR
            FIM
            """;

        String teste10 = """
            AUDITORIA SISTEMA_FINANCEIRO
            
            DEFINIR
            
            REGRA ADMIN_ACCESS
            NIVEL CRITICA
            SE USER_ROLE EQUALS "ADMIN"
            ACAO REJEITAR;
            
            REGRA PDF_UPLOAD
            NIVEL MEDIA
            SE FILE_TYPE EQUALS "PDF"
            ACAO NOTIFICAR;
            
            EXECUTAR
            FIM
            """;

        executarTeste("TESTE 1 - ARQUIVO VALIDO", teste1);
        executarTeste("TESTE 2 - FALTANDO FIM", teste2);
        executarTeste("TESTE 3 - SEM REGRA", teste3);
        executarTeste("TESTE 4 - SEM ACAO", teste4);
        executarTeste("TESTE 5 - SEM NIVEL", teste5);
        executarTeste("TESTE 6 - SEM AUDITORIA", teste6);
        executarTeste("TESTE 7 - SEM ID DO PROJETO", teste7);
        executarTeste("TESTE 8 - SEM DEFINIR", teste8);
        executarTeste("TESTE 9 - SEM PONTO E VIRGULA", teste9);
        executarTeste("TESTE 10 - DUAS REGRAS", teste10);
    }
}