Trabalho 1 - Compilador Didatico (Java)
=======================================

O compilador reconhece expressoes aritmeticas em notacao totalmente
parentesada, no formato (EXP OP EXP), por exemplo: ((100+50)*(30-10))

Arquivos
--------
AnaliseLexica.java   Analisador lexico (tambem define Token e TokenType)
Parser.java          Analisador sintatico (gera a arvore sintatica)
ArvoreSintatica.java Nos da arvore: Num, Soma, Mult, Sub, Div
Interpretador.java   Back-end interpretador (exercicio 3)
CodeGen.java         Gerador de codigo para a maquina de pilha (mantido;
                     nao e chamado pelo Compilador apos o exercicio 3)
Compilador.java      Classe principal do compilador
MaquinaPilha.java    Maquina de pilha (exercicio 4)
exemplo_expressao.txt   Entrada de exemplo para o Compilador
exemplo_instrucoes.txt  Entrada de exemplo para a MaquinaPilha

Como compilar e executar
------------------------
    javac *.java

    java Compilador exemplo_expressao.txt
    -> imprime o resultado da expressao: 3000

    java MaquinaPilha exemplo_instrucoes.txt
    -> imprime o resultado da execucao das instrucoes: 3000

ATENCAO: os dois programas usam tipos de arquivo diferentes.
  - Compilador   recebe um arquivo com uma EXPRESSAO (ex: (10-3))
  - MaquinaPilha recebe um arquivo com INSTRUCOES (ex: PUSH 10)
Passar um arquivo de instrucoes ao Compilador gera "Caractere invalido".

O que foi feito em cada exercicio
---------------------------------
(1) Numeros com mais de um digito
    - Token.lexema passou de char para String.
    - AnaliseLexica usa PushbackReader: ao encontrar um digito, continua
      lendo enquanto vierem digitos e devolve (unread) o primeiro
      caractere que nao for digito.
    - Parser faz Integer.parseInt diretamente sobre o lexema.

(2) Subtracao e divisao
    - Novos tokens SUB ('-') e DIV ('/') no analisador lexico.
    - Novos nos Sub e Div na arvore sintatica.
    - Parser.Op() reconhece os dois novos operadores.
    - CodeGen gera as instrucoes SUB e DIV.

(3) Back-end interpretador
    - Nova classe Interpretador: percorre a arvore e devolve o resultado
      (int) da expressao, em vez de gerar uma String de codigo.
    - Compilador.java passou a usar o Interpretador no lugar do CodeGen.

(4) Maquina de pilha
    - Classe MaquinaPilha: le o arquivo de instrucoes passado em args[0],
      executa cada instrucao sobre uma pilha de inteiros e imprime o
      resultado no PRINT.
    - Instrucoes: PUSH n, SUM, MULT, SUB, DIV, PRINT
    - Para SUB e DIV, o operando de baixo da pilha e o primeiro argumento
      (a SUB b = a - b; a DIV b = a / b).
    - Divisao e inteira (int), como no restante do compilador.

Exemplos
--------
    Expressao                  Resultado
    (123+45)                   168
    (10-3)                     7
    (20/4)                     5
    ((100+50)*(30-10))         3000
    ((100/5)/4)                5

Instrucoes equivalentes a ((100+50)*(30-10)):
    PUSH 100
    PUSH 50
    SUM
    PUSH 30
    PUSH 10
    SUB
    MULT
    PRINT