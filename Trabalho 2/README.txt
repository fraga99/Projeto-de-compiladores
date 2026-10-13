Analisador Léxico da linguagem MiniKotlin (JavaCC)
====================================================

Arquivos:
- MiniKotlin.jj   -> gramática JavaCC com a definição de todos os tokens
                      da linguagem MiniKotlin e a classe principal (main)
- exemplo.kt      -> exemplo do próprio enunciado (usado para conferir a saída)
- exemplo1.kt     -> programa de exemplo 1 (var, if, while, return, operadores
                      aritméticos +, -, *, /, comparação, ||, ==, readFloat)
- exemplo2.kt     -> programa de exemplo 2 (múltiplas funções com parâmetros,
                      tipos Float/Boolean/Void, chamada de função, &&, <,
                      true/false, identificadores com "_")

Como gerar e compilar (precisa do JavaCC instalado: `apt-get install javacc`
ou baixar o javacc.jar):

    javacc MiniKotlin.jj
    javac *.java

Como executar:

    java MiniKotlin exemplo.kt
    java MiniKotlin exemplo1.kt
    java MiniKotlin exemplo2.kt

Categorias de token reconhecidas e seus rótulos de saída:
    Palavra reservada  -> fun, main, var, if, while, return, print,
                           readFloat, true, false, Float, Boolean, Void
    Identificador       -> TOKEN_id
    Número              -> TOKEN_numliteral (inteiro, decimal e com expoente)
    Abre/Fecha parênteses, Abre/Fecha Chaves, Dois pontos, Ponto e virgula,
    Vírgula, Atribuição (=), Igual (==), Soma (+), Subtração (-),
    Multiplicação (*), Divisão (/), E lógico (&&), Ou lógico (||),
    Menor que (<), Maior que (>)
