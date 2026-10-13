fun main ()
{
var num_1 : Float;
var num_2 : Float;
var total_geral : Float;
var positivo : Boolean;
var condicao : Boolean;
num_1 = leitura();
num_2 = readFloat();
total_geral = soma(soma(num_1, num_2), 1.5E2);
positivo = ehPositivo(total_geral);
condicao = (positivo && (total_geral < 100.0));
mostraStatus(condicao);
if condicao
{
    print total_geral;
    while (condicao == true)
    {
        condicao = false;
    };
};
print (total_geral + 1E-2);
}

fun soma ( a : Float, b : Float ) : Float
{
var total : Float;
total = (a + b);
return total;
}

fun ehPositivo ( n : Float ) : Boolean
{
var resposta : Boolean;
resposta = (n > 0);
return resposta;
}

fun leitura () : Float
{
var valor : Float;
valor = readFloat();
return valor;
}

fun mostraStatus ( ok : Boolean ) : Void
{
if ok
{
    print true;
};
}
