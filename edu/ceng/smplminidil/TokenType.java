package edu.ceng.smplminidil;
public enum TokenType {
    
    LEFT_PAREN, RIGHT_PAREN, LEFT_BRACE, RIGHT_BRACE,
    SEMICOLON, EQUAL, BANG, BANG_EQUAL,
    EQUAL_EQUAL, GREATER, GREATER_EQUAL,
    LESS, LESS_EQUAL, PLUS, MINUS, STAR, SLASH, PERCENT,
    AND_AND, OR_OR,COMMA,

    
    IDENT, NUMBER,
    TRUE, FALSE,        
    LET,                
    IF, THEN, ELSE,     
    WHILE,              
    PRINT,              
    FOR,                

    EOF
}
