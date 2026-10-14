# Compiladores

Trabalhos da disciplina de Compiladores (UFPel). O repositório reúne três trabalhos:

| # | Trabalho | Tecnologia | Pasta |
|---|----------|-----------|-------|
| 1 | Compilador didático de expressões aritméticas + máquina de pilha | Java | [`trabalho1-compilador`](trabalho1-compilador) |
| 2 | Analisador léxico da linguagem MiniKotlin | JavaCC | [`trabalho2-lexico`](trabalho2-lexico) |
| 3 | Analisador sintático (parser) da linguagem MiniKotlin | JavaCC | [`trabalho3-parser`](trabalho3-parser) |

## Requisitos

- JDK 8 ou superior (`javac` e `java`)
- [JavaCC](https://javacc.github.io/javacc/) (trabalhos 2 e 3). No Ubuntu: `sudo apt install javacc`

---

## Trabalho 1 – Compilador didático

Compilador para expressões aritméticas em notação totalmente parentesada, no formato `(EXP OP EXP)`, por exemplo `((100+50)*(30-10))`. O projeto parte de um compilador didático já existente (análise léxica, análise sintática, árvore sintática e geração de código) e o estende em quatro exercícios.

### O que foi feito

1. **Números com mais de um dígito.** O analisador léxico passou a usar `PushbackReader`: ao encontrar um dígito, continua lendo enquanto vierem dígitos e devolve ao fluxo o primeiro caractere que não for dígito. O lexema do `Token` mudou de `char` para `String`.
2. **Subtração e divisão.** Novos tokens `SUB` e `DIV`, novos nós `Sub` e `Div` na árvore sintática, reconhecimento no parser e geração das instruções `SUB` e `DIV` no `CodeGen`.
3. **Back-end interpretador.** A nova classe `Interpretador` percorre a árvore sintática e devolve diretamente o resultado da expressão, no lugar de gerar uma `String` com código. O `Compilador` passou a usá-la. O `CodeGen` foi mantido no projeto, mas não é mais chamado pelo `main`.
4. **Máquina de pilha.** A classe `MaquinaPilha` lê um arquivo texto com instruções e imprime o resultado da execução.

### Compilar e executar

```bash
cd trabalho1-compilador
javac *.java

java Compilador exemplo_expressao.txt     # arquivo com uma EXPRESSÃO
java MaquinaPilha exemplo_instrucoes.txt  # arquivo com INSTRUÇÕES
```

Os dois programas usam tipos de arquivo diferentes. Passar um arquivo de instruções ao `Compilador` resulta em `Caractere inválido`.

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
- O programa de exemplo `exemplo1.kt` e o `exemplo2.kt` cobrem quase todas as construções da linguagem.

---

## Trabalho 3 – Parser da MiniKotlin

Analisador sintático da MiniKotlin em JavaCC, construído sobre o mesmo analisador léxico do trabalho 2. Se o programa estiver correto, imprime `Análise sintática concluída: programa correto!`. Caso contrário, mostra o erro sintático (ou léxico) com linha e coluna.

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

**Recursão à esquerda** (trocada por repetição):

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
└── trabalho3-parser/
    ├── MiniKotlin.jj
    ├── exemplo1.kt
    ├── exemplo2.kt
    └── exemplo_erro.kt
```
