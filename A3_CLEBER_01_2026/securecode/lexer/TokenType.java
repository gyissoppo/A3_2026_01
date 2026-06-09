package com.securecode.lexer;

public enum TokenType {
    // Palavras-chave estruturais
    AUDITORIA, DEFINIR, EXECUTAR, FIM, REGRA, NIVEL, SE, ACAO,
    
    // Chaves válidas
    TOKEN, SCOPE, USER_ROLE, FILE_TYPE, PERMISSION,
    
    // Operadores
    CONTAINS, EQUALS, MATCHES, NOT, AND, OR,
    
    // Níveis de Prioridade
    BAIXA, MEDIA, ALTA, CRITICA,
    
    // Resultados/Ações
    REJEITAR, NOTIFICAR, SOLICITAR_MFA, LOG_ERROR,
    
    // Dinâmicos (valores que mudam)
    ID,          // Ex: SISTEMA_WEB, BloquearAcesso (Nomes)
    VALOR,       // Ex: "ADMIN", "ANONIMO" (Textos entre aspas)
    
    // Sinais
    SEMICOLON,   // O ponto e vírgula ;
    EOF          // Fim do arquivo (End Of File)
}
