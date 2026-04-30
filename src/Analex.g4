lexer grammar Analex;

VARIABLES: 'VARIABLES';
INSTRUCTIONS:'INSTRUCTIONS';
IDENT: ('a'..'z'|'A'..'Z')+;
NUMBER:('0'..'9')+;
ASSIGN: '=';
PLUS: '+';
MINUS: '-';
BY: '*';
DIV: '/';
COMMA:',';
SEMI:';';
OPENPARENTHESIS:'(';
CLOSEDPARENTHESIS:')';
BT:('\t'|' ') ->skip;
FL:'\r'?'\n' ->skip;
COM: '//' (.)*? FL ->skip;