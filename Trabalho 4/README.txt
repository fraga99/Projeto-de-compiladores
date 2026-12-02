Trabalho Final - Compilador da linguagem MiniKotlin (JavaCC)
============================================================

O compilador le um programa MiniKotlin, constroi a arvore sintatica
(traducao dirigida por sintaxe, com as classes do pacote ast fornecidas
pelo professor) e percorre a arvore gerando um arquivo Java
semanticamente equivalente.

Arquivos
--------
MiniKotlin.jj       Compilador completo: analisador lexico, analisador
                    sintatico com acoes semanticas (constroi a arvore) e
                    gerador de codigo Java (metodo geraCodigo)
ast/                Classes da arvore sintatica (ArvoreSintatica.zip, sem
                    alteracoes)
exemplo1.kt         Exemplo 1: fatorial e fibonacci recursivos, while, if,
                    funcoes com/sem retorno, readFloat, &&, ==
exemplo2.kt         Exemplo 2: numeros primos ate um limite lido, funcoes
                    com parametros, chamada como comando e como expressao,
                    while aninhado, literais com expoente, ||, true/false
exemplos_gerados/   Codigo Java que o compilador gera para os dois exemplos

Como usar
---------
    javacc MiniKotlin.jj
    javac ast/*.java *.java

    java MiniKotlin exemplo1.kt       gera exemplo1.java (ao lado do .kt)
    javac exemplo1.java
    echo 5 | java exemplo1            executa o programa traduzido

Resultado esperado para a entrada 5 no exemplo1:
    120.0 / 0.0 1.0 1.0 2.0 3.0 / 7.5 / 10.0
Resultado esperado para a entrada 20 no exemplo2:
    2.0 3.0 5.0 7.0 11.0 13.0 17.0 19.0 / 8.0 / true / false / 19.9

Em caso de erro lexico ou sintatico, o compilador mostra a mensagem com
linha e coluna e NAO gera o arquivo Java.

Arvore sintatica (acoes semanticas)
-----------------------------------
Cada regra do parser devolve um no da arvore:

  KOTLIN -> Prog             MAIN -> Main
  VARDECL -> ArrayList<VarDecl>      SEQCOMANDOS -> ArrayList<Comando>
  COMANDO -> CAtribuicao | CReadInput | CChamadaFun | CIf | CWhile |
             CReturn | CPrint
  EXP/FATOR -> EOpExp | EVar | EFloat | ETrue | EFalse | EChamadaFun
  FUNC -> Fun                LISTAARG -> ArrayList<ParamFormalFun>
  LISTAEXP -> ArrayList<Exp>

O campo "linha" dos comandos recebe a linha do primeiro token do comando.
A gramatica e a do trabalho 3 (sem recursao a esquerda, com fatoracao a
esquerda). Os nomes das regras no .jj foram ajustados para nao colidirem
com os nomes das classes (ex: MainProg, VarDecls, Funcs).

Traducao MiniKotlin -> Java
---------------------------
  Float / Boolean / Void   ->  float / boolean / void
  funcao main              ->  public static void main(String[] _args)
  demais funcoes           ->  metodos static da classe gerada
  var x : Float;           ->  float x = 0.0f;   (Boolean: false)
                               (inicializacao evita erro de variavel nao
                               inicializada do Java)
  x = readFloat();         ->  x = _in.nextFloat();  (Scanner com Locale.US,
                               entende "3.5" em qualquer maquina)
  print e;                 ->  System.out.println(e);
  if e { ... };            ->  if (e) { ... }
  while e { ... };         ->  while (e) { ... }
  literais numericos       ->  float (9.0 -> 9.0f, 1.5E2 -> 150.0f)
  operadores               ->  iguais (+ - * / && || < > ==); as operacoes
                               continuam parentesadas, mantendo a ordem de
                               avaliacao do MiniKotlin

Detalhes tratados na geracao:
 - Nome da classe gerada = nome do arquivo de entrada sem extensao
   (caracteres invalidos viram "_"; se colidir com uma classe do compilador,
   ganha o sufixo "_saida", para nao sobrescreve-lo).
 - Identificadores iguais a palavras do Java (int, class, args, System,
   wait...) recebem "_" no final. Isso nunca colide com identificadores
   MiniKotlin, que nao terminam em "_".
 - Funcao nao void cujo corpo nao termina em return recebe um retorno
   padrao no final (o Java exige return em todos os caminhos).
 - return dentro do main ou de funcao Void vira "return;".

Limitacoes
----------
O compilador nao faz analise semantica (tipos, variaveis nao declaradas
etc.). Programas com esse tipo de erro geram um
arquivo Java que o javac recusa, e o javac aponta o erro.