# MiniDil Grameri (Türkçe EBNF)

program       = { statement } ;

statement     = varDecl | assign | printStmt | ifStmt | whileStmt | forStmt | block ;

varDecl       = "tanım" IDENT "=" expression ";" ;
assign        = IDENT "=" expression ";" ;
printStmt     = "yaz" expression ";" ;

ifStmt        = "eğer" "(" expression ")" "ise" block [ "değilse" block ] ;
whileStmt     = "(" expression ")" "doğruyken" block ;
forStmt       = "dön" "(" assign "," expression "," assign ")" block ;

block         = "{" { statement } "}" ;

expression    = logicOr ;
logicOr       = logicAnd { "||" logicAnd } ;
logicAnd      = equality { "&&" equality } ;
equality      = comparison { ( "==" | "!=" ) comparison } ;
comparison    = term { ( "<" | "<=" | ">" | ">=" ) term } ;
term          = factor { ( "+" | "-" ) factor } ;
factor        = unary  { ( "*" | "/" | "%" ) unary } ;
unary         = ( "!" | "-" ) unary | primary ;
primary       = NUMBER | "doğru" | "yanlış" | IDENT | "(" expression ")" ;

IDENT         = letter { letter | digit | "_" } ;
NUMBER        = digit { digit } ;