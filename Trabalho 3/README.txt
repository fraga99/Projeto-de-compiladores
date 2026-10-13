Parser (Analisador Sintatico) da linguagem MiniKotlin - JavaCC
================================================================

Arquivos:
- MiniKotlin.jj    -> analisador lexico (do trabalho anterior) + parser
- exemplo1.kt      -> variaveis, readFloat, operadores aritmeticos/logicos,
                       comparacoes, if, while, print, true/false
- exemplo2.kt      -> main + varias funcoes (com e sem parametros, tipos
                       Float/Boolean/Void), chamadas aninhadas, return,
                       literais com expoente, identificadores com "_"
- exemplo_erro.kt  -> programa com erro sintatico (para demonstrar a
                       mensagem de erro)

Gerar, compilar e executar:

    javacc MiniKotlin.jj
    javac *.java
    java MiniKotlin exemplo1.kt

Saida em caso de sucesso:
    Analise sintatica concluida: programa correto!
Em caso de erro, e mostrado o erro sintatico (ou lexico) com linha e coluna.

Adaptacoes feitas na gramatica (o JavaCC nao aceita recursao a esquerda nem
alternativas com o mesmo prefixo) - detalhes nos comentarios do .jj:
  - VARDECL, SEQCOMANDOS, LISTAEXP, LISTAARG, FUNC: recursao a esquerda
    trocada por repeticao ( )* / ( )+
  - COMANDO: as 3 alternativas que comecam com id foram fatoradas
  - FATOR: id | id "(" LISTAEXP? ")"  ->  id ( "(" LISTAEXP? ")" )?
