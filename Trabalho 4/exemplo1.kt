// Exemplo 1: recursao (fatorial e fibonacci), while, if, funcoes
// com e sem retorno, readFloat, operadores aritmeticos e logicos.
fun main ()
{
var n : Float;
var i : Float;
var par : Boolean;
n = readFloat();
print fatorial(n);
i = 0;
while (i < n)
{
    print fib(i);
    i = (i + 1);
};
par = ehPar(n);
if par
{
    print true;
};
if ((n > 3) && (par == false))
{
    print media(n, 10);
};
imprimeDobro(n);
}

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

fun fib ( k : Float ) : Float
{
var r : Float;
r = k;
if (k > 1)
{
    r = (fib((k - 1)) + fib((k - 2)));
};
return r;
}

fun ehPar ( x : Float ) : Boolean
{
var resposta : Boolean;
while (x > 1)
{
    x = (x - 2);
};
resposta = (x == 0);
return resposta;
}

fun media ( a : Float, b : Float ) : Float
{
return ((a + b) / 2);
}

fun imprimeDobro ( v : Float ) : Void
{
print (v * 2);
}
