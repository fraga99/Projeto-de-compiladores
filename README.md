# Compiladores

Trabalhos da disciplina de Compiladores (UFPel). O repositório reúne quatro trabalhos:

| # | Trabalho | Tecnologia | Pasta |
|---|----------|-----------|-------|
| 1 | Compilador didático de expressões aritméticas + máquina de pilha | Java | [`trabalho1-compilador`](trabalho1-compilador) |
| 2 | Analisador léxico da linguagem MiniKotlin | JavaCC | [`trabalho2-lexico`](trabalho2-lexico) |
| 3 | Analisador sintático (parser) da linguagem MiniKotlin | JavaCC | [`trabalho3-parser`](trabalho3-parser) |
| 4 | Compilador da MiniKotlin para Java (tradução dirigida por sintaxe) | JavaCC | [`trabalho4-compilador-minikotlin`](trabalho4-compilador-minikotlin) |

Os trabalhos 2, 3 e 4 são incrementais: o parser do 3 reaproveita os tokens do 2, e o compilador do 4 acrescenta ações semânticas e geração de código ao parser do 3.

## Requisitos

- JDK 8 ou superior (`javac` e `java`)
- [JavaCC](https://javacc.github.io/javacc/) (trabalhos 2, 3 e 4). No Ubuntu: `sudo apt install javacc`

---

## Trabalho 1 – Compilador didático

Compilador para expressões aritméticas em notação totalmente parentesada, no formato `(EXP OP EXP)`, por exemplo `((100+50)*(30-10))`. O projeto parte de um compilador didático já existente (análise léxica, análise sintática, árvore sintática e geração de código) e o estende em quatro exercícios.

### O que foi feito

1. **Números com mais de um dígito.** O analisador léxico passou a usar `PushbackReader`: ao encontrar um dígito, continua lendo enquanto vierem dígitos e devolve ao fluxo o primeiro caractere que não for dígito. O lexema do `Token` mudou de `char` para `String`.
2. **Subtração e divisão.** Novos tokens `SUB` e `DIV`, novos nós `Sub` e `Div` na árvore sintática, reconhecimento no parser e geração das instruções `SUB` e `DIV` no `CodeGen`.
3. **Back-end interpretador.** A nova classe `Interpretador` percorre a árvore sintática e devolve diretamente o resultado da expressão, no lugar de gerar uma `String` com código. O interpretador é usado com a opção `-interpreta`; sem ela, o `Compilador` imprime o código de pilha gerado pelo `CodeGen`.
4. **Máquina de pilha.** A classe `MaquinaPilha` lê um arquivo texto com instruções e imprime o resultado da execução.

### Compilar e executar

```bash
cd trabalho1-compilador
javac *.java

java Compilador exemplo_expressao.txt                # imprime o código da máquina de pilha (PUSH, SUM...)
java Compilador exemplo_expressao.txt -interpreta    # back-end interpretador: imprime o resultado
java MaquinaPilha exemplo_instrucoes.txt             # executa um arquivo de INSTRUÇÕES
```

Fluxo completo (compilar para código de pilha e executar):

```bash
java Compilador exemplo_expressao.txt > saida.txt
java MaquinaPilha saida.txt
```

O `Compilador` recebe um arquivo com uma **expressão** e a `MaquinaPilha` recebe um arquivo com **instruções**. Passar um arquivo de instruções ao `Compilador` resulta em `Caractere inválido`.

### Instruções da máquina de pilha

| Instrução | Efeito |
|-----------|--------|
| `PUSH n`  | empilha o inteiro `n` |
| `SUM`     | desempilha `b` e `a`, empilha `a + b` |
| `MULT`    | desempilha `b` e `a`, empilha `a * b` |
| `SUB`     | desempilha `b` e `a`, empilha `a - b` |
| `DIV`     | desempilha `b` e `a`, empilha `a / b` (divisão inteira) |
| `PRINT`   | imprime o topo da pilha |

### Exemplos

| Expressão | Resultado |
|-----------|-----------|
| `(123+45)` | 168 |
| `(10-3)` | 7 |
| `(20/4)` | 5 |
| `((100+50)*(30-10))` | 3000 |
| `((100/5)/4)` | 5 |
| `((20*2)+(400/40))` | 50 |

Instruções equivalentes a `((100+50)*(30-10))`:

```
PUSH 100
PUSH 50
SUM
PUSH 30
PUSH 10
SUB
MULT
PRINT
```

---

## Trabalho 2 – Analisador léxico da MiniKotlin

Analisador léxico da linguagem MiniKotlin escrito em JavaCC. Para cada token do programa de entrada, imprime a categoria e o lexema.

### Tokens reconhecidos

- **Palavras reservadas:** `fun`, `main`, `var`, `if`, `while`, `return`, `print`, `readFloat`, `true`, `false`, `Float`, `Boolean`, `Void`
- **Identificador:** `letra letraoudigito* finalsublinhado*`, onde `finalsublinhado` é `_` seguido de um ou mais letras ou dígitos (aceita `num_1`, `total_geral`)
- **Número:** dígitos, parte decimal opcional e expoente opcional (`9`, `9.0`, `1.5E2`, `1E-2`)
- **Símbolos e operadores:** `( ) { } : ; ,` e `= == + - * / && || < >`
- **Comentários de linha** (`//`) são ignorados

### Executar

```bash
cd trabalho2-lexico
javacc MiniKotlin.jj
javac *.java
java MiniKotlin exemplo.kt
```

### Exemplo

Entrada (`exemplo.kt`):

```kotlin
fun main ()
{
var teste : Float;
teste = 9.0;
print teste;
}
```

Saída:

```
Palavra reservada: fun
Palavra reservada: main
Abre parênteses: (
Fecha parênteses: )
Abre Chaves: {
Palavra reservada: var
Identificador: teste
Dois pontos: :
Palavra reservada: Float
Ponto e virgula: ;
Identificador: teste
Atribuição: =
Número: 9.0
Ponto e virgula: ;
Palavra reservada: print
Identificador: teste
Ponto e virgula: ;
Fecha chaves: }
```

### Observações de implementação

- As palavras reservadas são declaradas **antes** do token de identificador, para que `fun` não seja reconhecida como `Identificador`.
- O arquivo `.jj` é mantido em **ASCII puro**, com os acentos das mensagens escritos como escapes Unicode (`\u00ea` etc.). Isso evita acentos quebrados em máquinas em que o `javacc` lê o arquivo com um encoding diferente de UTF-8.
- Os programas `exemplo1.kt` e `exemplo2.kt` cobrem quase todas as construções da linguagem.

---

## Trabalho 3 – Parser da MiniKotlin

Analisador sintático da MiniKotlin em JavaCC, construído sobre o mesmo analisador léxico do trabalho 2. Primeiro imprime a lista de tokens (no mesmo formato do trabalho 2) e, se o programa estiver correto, em seguida `Análise sintática concluída: programa correto!`. Caso contrário, mostra o erro sintático (ou léxico) com linha e coluna.

### Gramática

```
KOTLIN      -> MAIN FUNC?
MAIN        -> "fun" "main" "(" ")" "{" VARDECL SEQCOMANDOS "}"
VARDECL     -> VARDECL "var" id ":" TIPO ";" | vazio
TIPO        -> "Float" | "Boolean" | "Void"
SEQCOMANDOS -> SEQCOMANDOS COMANDO | vazio
COMANDO     -> id "=" EXP ";"
             | id "(" LISTAEXP? ")" ";"
             | "if" EXP "{" SEQCOMANDOS "}" ";"
             | "while" EXP "{" SEQCOMANDOS "}" ";"
             | id "=" "readFloat" "(" ")" ";"
             | "return" EXP ";"
             | "print" EXP ";"
EXP         -> "(" EXP OP EXP ")" | FATOR
FATOR       -> id | id "(" LISTAEXP? ")" | numliteral | "true" | "false"
OP          -> "+" | "-" | "*" | "/" | "&&" | "||" | "<" | ">" | "=="
LISTAEXP    -> EXP | LISTAEXP "," EXP
FUNC        -> FUNC "fun" id "(" LISTAARG? ")" ":" TIPO "{" VARDECL SEQCOMANDOS "}"
             | "fun" id "(" LISTAARG? ")" ":" TIPO "{" VARDECL SEQCOMANDOS "}"
LISTAARG    -> id ":" TIPO | LISTAARG "," id ":" TIPO
```

### Adaptações para o JavaCC

O JavaCC gera parsers descendentes preditivos, que não aceitam recursão à esquerda nem alternativas com o mesmo prefixo.

**Recursão à esquerda** (trocada por repetição, no padrão `E -> E B | C` vira `C B*`):

| Regra original | Versão no JavaCC |
|----------------|------------------|
| `VARDECL -> VARDECL "var" id ":" TIPO ";" \| vazio` | `( "var" id ":" TIPO ";" )*` |
| `SEQCOMANDOS -> SEQCOMANDOS COMANDO \| vazio` | `( COMANDO )*` |
| `LISTAEXP -> EXP \| LISTAEXP "," EXP` | `EXP ( "," EXP )*` |
| `LISTAARG -> id ":" TIPO \| LISTAARG "," id ":" TIPO` | `id ":" TIPO ( "," id ":" TIPO )*` |
| `FUNC -> FUNC "fun" ... \| "fun" ...` | `( "fun" ... )+` |

**Fatoração à esquerda** (prefixo comum):

- `COMANDO`: três alternativas começam com `id`, fatoradas em  
  `id ( "=" ( "readFloat" "(" ")" | EXP ) | "(" LISTAEXP? ")" ) ";"`
- `FATOR`: `id \| id "(" LISTAEXP? ")"` virou `id ( "(" LISTAEXP? ")" )?`

O JavaCC gerou o parser sem nenhum aviso de conflito de escolha.

### Executar

```bash
cd trabalho3-parser
javacc MiniKotlin.jj
javac *.java
java MiniKotlin exemplo1.kt
```

### Exemplos

- `exemplo1.kt`: variáveis, `readFloat`, operadores aritméticos, lógicos e de comparação, `if`, `while`, `print`, `true` e `false`.
- `exemplo2.kt`: `main` e várias funções (com e sem parâmetros, tipos `Float`, `Boolean` e `Void`), chamadas aninhadas, `return`, literais com expoente e identificadores com `_`.
- `exemplo_erro.kt`: programa com erro sintático, para mostrar a mensagem de erro.

Pela gramática, a função `main` vem **primeiro** e as demais funções depois dela.

---

## Trabalho 4 – Compilador da MiniKotlin para Java

Compilador completo da MiniKotlin, escrito em JavaCC com **tradução dirigida por sintaxe**. Ele lê um programa `.kt`, constrói a árvore sintática por meio de ações semânticas nas regras do parser e, em seguida, percorre a árvore gerando um arquivo **Java** semanticamente equivalente ao programa original.

```
programa.kt ──► analisador léxico ──► parser + ações semânticas ──► árvore (Prog)
                                                                        │
                                  programa.java ◄── geraCodigo(Prog) ◄──┘
```

### Árvore sintática

Usa obrigatoriamente as classes do pacote `ast` fornecidas pelo professor (`ArvoreSintatica.zip`), incluídas na pasta sem nenhuma alteração. Cada regra do parser devolve um nó da árvore:

| Regra | O que devolve |
|-------|---------------|
| `KOTLIN` | `Prog` |
| `MAIN` | `Main` |
| `VARDECL` | `ArrayList<VarDecl>` |
| `SEQCOMANDOS` | `ArrayList<Comando>` |
| `COMANDO` | `CAtribuicao`, `CReadInput`, `CChamadaFun`, `CIf`, `CWhile`, `CReturn` ou `CPrint` |
| `EXP` / `FATOR` | `EOpExp`, `EVar`, `EFloat`, `ETrue`, `EFalse` ou `EChamadaFun` |
| `FUNC` | `Fun` |
| `LISTAARG` | `ArrayList<ParamFormalFun>` |
| `LISTAEXP` | `ArrayList<Exp>` |

Os comandos recebem como primeiro argumento a linha do seu primeiro token (campo `linha`). A gramática é a do trabalho 3; só os nomes das regras no `.jj` foram ajustados para não colidirem com os das classes (`MainProg`, `VarDecls`, `Funcs`...).

### Geração de código

O `main` abre o arquivo, chama `parser.KOTLIN()` e passa o `Prog` para `geraCodigo(Prog, String)`, que escreve `<nome>.java` ao lado do `.kt` (`<nome>` é o nome do arquivo de entrada sem a extensão). Em caso de erro léxico ou sintático, a mensagem mostra linha e coluna e **nenhum arquivo é gerado**.

| MiniKotlin | Java gerado |
|------------|-------------|
| `Float`, `Boolean`, `Void` | `float`, `boolean`, `void` |
| `fun main ()` | `public static void main(String[] _args)` |
| demais funções | métodos `static` da classe gerada |
| `var x : Float;` | `float x = 0.0f;` (`Boolean`: `false`) |
| `x = readFloat();` | `x = _in.nextFloat();` |
| `print e;` | `System.out.println(e);` |
| `if e { ... };` | `if (e) { ... }` |
| `while e { ... };` | `while (e) { ... }` |
| literal `1.5E2` | `150.0f` |
| `+ - * / && \|\| < > ==` | os mesmos operadores, mantendo a ordem de avaliação |

Detalhes tratados na geração:

- As variáveis locais são inicializadas, para o Java não reclamar de "variável pode não ter sido inicializada".
- O `readFloat` usa um `Scanner` com `Locale.US`, então `3.5` funciona em qualquer máquina, mesmo com o sistema em português.
- Identificadores iguais a palavras do Java (`int`, `class`, `args`, `System`...) recebem `_` no final. Isso nunca colide com identificadores MiniKotlin, que não terminam em `_`.
- Uma função não `void` cujo corpo não termina em `return` recebe um retorno padrão no final, porque o Java exige `return` em todos os caminhos.
- `return` dentro do `main` ou de uma função `Void` vira `return;`.
- Se o nome do arquivo colidir com uma classe do compilador (por exemplo `MiniKotlin.kt`), a classe gerada ganha o sufixo `_saida`, para não sobrescrevê-lo.

Exemplo de tradução (trecho do `exemplo1.kt`):

```kotlin
fun fatorial ( n : Float ) : Float
{
var r : Float;
r = 1;
if (n > 1)
{
    r = (n * fatorial((n - 1)));
};
return r;
}
```

```java
static float fatorial(float n) {
    float r = 0.0f;
    r = 1.0f;
    if (n > 1.0f) {
        r = n * fatorial(n - 1.0f);
    }
    return r;
}
```

### Executar

```bash
cd trabalho4-compilador-minikotlin
javacc MiniKotlin.jj
javac ast/*.java *.java

java MiniKotlin exemplo1.kt      # gera exemplo1.java
javac exemplo1.java
echo 5 | java exemplo1           # executa o programa traduzido
```

### Exemplos

- `exemplo1.kt`: fatorial e fibonacci recursivos, `while`, `if`, funções com e sem retorno, `readFloat`, `&&` e `==`.
- `exemplo2.kt`: números primos até um limite lido, funções com parâmetros, chamada de função como comando e como expressão, `while` aninhado, literais com expoente, `||` e `true`/`false`.
- `exemplos_gerados/`: o código Java que o compilador produz para os dois exemplos.

Resultados esperados:

| Programa | Entrada | Saída |
|----------|---------|-------|
| `exemplo1` | `5` | `120.0`, `0.0`, `1.0`, `1.0`, `2.0`, `3.0`, `7.5`, `10.0` |
| `exemplo2` | `20` | `2.0`, `3.0`, `5.0`, `7.0`, `11.0`, `13.0`, `17.0`, `19.0`, `8.0`, `true`, `false`, `19.9` |

### Limitações

O compilador não faz análise semântica (checagem de tipos, variáveis não declaradas etc.), pois o enunciado não pede. Um programa com esse tipo de erro gera um arquivo Java que o `javac` recusa, e é o `javac` que aponta o problema.

---

## Estrutura do repositório

```
.
├── README.md
├── trabalho1-compilador/
│   ├── AnaliseLexica.java
│   ├── ArvoreSintatica.java
│   ├── Parser.java
│   ├── CodeGen.java
│   ├── Interpretador.java
│   ├── Compilador.java
│   ├── MaquinaPilha.java
│   ├── exemplo_expressao.txt
│   └── exemplo_instrucoes.txt
├── trabalho2-lexico/
│   ├── MiniKotlin.jj
│   ├── exemplo.kt
│   ├── exemplo1.kt
│   └── exemplo2.kt
├── trabalho3-parser/
│   ├── MiniKotlin.jj
│   ├── exemplo1.kt
│   ├── exemplo2.kt
│   └── exemplo_erro.kt
└── trabalho4-compilador-minikotlin/
    ├── MiniKotlin.jj
    ├── ast/                  (classes da árvore sintática, fornecidas pelo professor)
    ├── exemplo1.kt
    ├── exemplo2.kt
    ├── exemplos_gerados/
    │   ├── exemplo1.java
    │   └── exemplo2.java
    └── README.txt
```
