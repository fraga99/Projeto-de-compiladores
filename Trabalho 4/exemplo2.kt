// Exemplo 2: numeros primos ate um limite lido da entrada.
// Usa funcoes com parametros, chamada como comando e como expressao,
// while aninhado com if, literais com expoente, true/false e ||.
fun main ()
{
var limite : Float;
var i : Float;
var qtd : Float;
var ehP : Boolean;
var pequeno : Boolean;
limite = readFloat();
i = 2;
qtd = 0;
while (i < (limite + 1))
{
    ehP = primo(i);
    if ehP
    {
        print i;
        qtd = (qtd + 1);
    };
    i = (i + 1);
};
print qtd;
pequeno = ((qtd < 1.5E1) || false);
informa(pequeno);
informa((qtd > 100));
print (limite - 1E-1);
}

fun resto ( a : Float, b : Float ) : Float
{
while (a > (b - 1))
{
    a = (a - b);
};
return a;
}

fun primo ( n : Float ) : Boolean
{
var d : Float;
var r : Boolean;
d = 2;
r = true;
while ((d * d) < (n + 1))
{
    if (resto(n, d) == 0)
    {
        r = false;
    };
    d = (d + 1);
};
return r;
}

fun informa ( achou : Boolean ) : Void
{
if achou
{
    print true;
};
if (achou == false)
{
    print false;
};
}
