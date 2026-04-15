import java_cup.runtime.*;

%%
%class Lexer
%cup
%line
%column

%{
    private Symbol symbol(int type) {
        return new Symbol(type, yyline, yycolumn, yytext());
    }
    private Symbol symbol(int type, Object value) {
        return new Symbol(type, yyline, yycolumn, value);
    }
%}

/* Expresiones Regulares */
LineTerminator = \r|\n|\r\n
WhiteSpace     = {LineTerminator} | [ \t\f]
StringLiteral  = \"([^\"\\]|\\.)*\"
Number         = -?(0|[1-9][0-9]*)(\.[0-9]+)?([eE][+-]?[0-9]+)?

%%

<YYINITIAL> {
    "{"            { return symbol(sym.LBRACE); }
    "}"            { return symbol(sym.RBRACE); }
    "["            { return symbol(sym.LBRACKET); }
    "]"            { return symbol(sym.RBRACKET); }
    ","            { return symbol(sym.COMMA); }
    ":"            { return symbol(sym.COLON); }
    "true"         { return symbol(sym.TRUE, true); }
    "false"        { return symbol(sym.FALSE, false); }
    "null"         { return symbol(sym.NULL, null); }
    {StringLiteral} { return symbol(sym.STRING, yytext().substring(1, yytext().length()-1)); }
    {Number}        { return symbol(sym.NUMBER, yytext()); }
    {WhiteSpace}    { /* Ignorar */ }
}

[^] { throw new Error("Carácter ilegal <"+yytext()+"> en línea "+yyline+", columna "+yycolumn); }