parser grammar Anasint;
options{
   tokenVocab=Analex;
   }

program: variable_declaration instructions EOF;

variable_declaration: VARIABLES variables SEMI;

variables: IDENT COMMA variables
   | IDENT
   ;

instructions: INSTRUCTIONS (assignment)* ;

assignment: IDENT ASSIGN expression SEMI ;

expression: expression (BY|DIV|PLUS|MINUS) expression
   | NUMBER
   | IDENT OPENPARENTHESIS CLOSEDPARENTHESIS
   | IDENT
   | OPENPARENTHESIS expression CLOSEDPARENTHESIS
   ;