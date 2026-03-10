grammar StateModel;

model
    : st_block tr_block
    ;

st_block
    : 'states' '{' st_item* '}'
    ;

st_item
    : ('initial')? STATE_ID '{' (L_ID (',' L_ID)*)? '}' ('error')?
    ;

tr_block
    : 'transitions' '{' (scheme | link)* '}'
    ;

scheme
    : 'trans' ('normal' | 'error') L_ID
    ;

link
    : L_ID ':' STATE_ID '->' STATE_ID
    ;

STATE_ID : [A-Z][A-Z0-9]* ;
L_ID : [a-z][a-z0-9]* ;

WS : [ \t\r\n]+ -> skip ;
COMMENT : '//' ~[\r\n]* -> skip ;