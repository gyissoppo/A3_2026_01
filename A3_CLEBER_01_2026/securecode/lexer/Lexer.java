package com.securecode.lexer;

import java.util.ArrayList;
import java.util.List;

public class Lexer {
    private final String input;
    private int pos = 0;
    private int line = 1;
    private int column = 1;

    public Lexer(String input) {
        this.input = input;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();

        while (pos < input.length()) {
            char current = input.charAt(pos);

            if (Character.isWhitespace(current)) {
                if (current == '\n') {
                    line++;
                    column = 1;
                } else {
                    column++;
                }
                pos++;
                continue;
            }

            if (current == ';') {
                tokens.add(new Token(TokenType.SEMICOLON, ";", line, column));
                pos++;
                column++;
                continue;
            }

            if (current == '"') {
                int startCol = column;
                StringBuilder sb = new StringBuilder();
                pos++; column++;


                
                while (pos < input.length() && input.charAt(pos) != '"') {
                    sb.append(input.charAt(pos));
                    pos++; column++;
                }
                
                pos++; column++;
                tokens.add(new Token(TokenType.VALOR, sb.toString(), line, startCol));
                continue;
            }

            if (Character.isLetter(current) || current == '_') {
                int startCol = column;
                StringBuilder sb = new StringBuilder();
                
                while (pos < input.length() && (Character.isLetterOrDigit(input.charAt(pos)) || input.charAt(pos) == '_')) {
                    sb.append(input.charAt(pos));
                    pos++; column++;
                }
                
                String word = sb.toString();
                TokenType type;

                try {
                    type = TokenType.valueOf(word);
                } catch (IllegalArgumentException e) {
                    type = TokenType.ID;
                }
                
                tokens.add(new Token(type, word, line, startCol));
                continue;
            }

            throw new RuntimeException("Erro Léxico: Caractere inválido '" + current + "' na linha " + line + ", coluna " + column);
        }

        tokens.add(new Token(TokenType.EOF, "", line, column));
        return tokens;
    }
}
