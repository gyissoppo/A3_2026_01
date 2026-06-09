package com.securecode.parser;

import com.securecode.lexer.Token;
import com.securecode.lexer.TokenType;
import java.util.List;

public class Parser {
    private final List<Token> tokens;
    private int current = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public void parse() {
        match(TokenType.AUDITORIA, "Esperava a palavra-chave 'AUDITORIA' no início do arquivo.");

        match(TokenType.ID, "Esperava o nome do projeto (ID) após 'AUDITORIA'.");

        match(TokenType.DEFINIR, "Esperava a palavra-chave 'DEFINIR' para iniciar o bloco de regras.");

        System.out.println("LOG: Entrando no bloco de regras...");
        parseRegras();

        match(TokenType.EXECUTAR, "Esperava a palavra-chave 'EXECUTAR' após o bloco de regras.");
        match(TokenType.FIM, "Esperava a palavra-chave 'FIM' para encerrar o programa.");

        match(TokenType.EOF, "Texto detectado após o encerramento 'FIM'.");
        
        System.out.println("Sucesso Sintático: O arquivo segue perfeitamente a estrutura da EBNF!");
    }

    private void parseRegras() {

        int quantidadeRegras = 0;

        while (check(TokenType.REGRA)) {

            parseRegra();

            quantidadeRegras++;
        }

        if (quantidadeRegras == 0) {
            throw new RuntimeException(
                    "Erro Sintático: Pelo menos uma regra deve ser declarada."
            );
        }
    }

    private void parseRegra() {

        match(TokenType.REGRA,
                "Esperava REGRA");

        match(TokenType.ID,
                "Esperava o identificador da regra");

        match(TokenType.NIVEL,
                "Esperava NIVEL");

        advance();

        match(TokenType.SE,
                "Esperava SE");

        advance();
        advance();
        match(TokenType.VALOR,
                "Esperava valor");

        match(TokenType.ACAO,
                "Esperava ACAO");

        advance();

        match(TokenType.SEMICOLON,
                "Esperava ';'");
    }

    private Token match(TokenType expectedType, String errorMessage) {
        if (check(expectedType)) {
            return advance();
        }
        Token errorToken = peek();
        throw new RuntimeException("Erro Sintático na Linha " + errorToken.line + ", Coluna " + errorToken.column + ": " + errorMessage);
    }

    private boolean check(TokenType type) {
        if (isAtEnd()) return type == TokenType.EOF;
        return peek().type == type;
    }

    private Token advance() {
        if (!isAtEnd()) current++;
        return tokens.get(current - 1);
    }

    private boolean isAtEnd() {
        return peek().type == TokenType.EOF;
    }

    private Token peek() {
        return tokens.get(current);
    }
}
