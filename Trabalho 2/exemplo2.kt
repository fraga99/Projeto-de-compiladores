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

fun mostraStatus ( ok : Boolean ) : Void
{
if ok
{
    print true;
}
;
}

fun main ()
{
var num_1 : Float;
var num_2 : Float;
var total_geral : Float;
var positivo : Boolean;
var condicao : Boolean;
num_1 = readFloat();
num_2 = readFloat();
total_geral = soma(num_1, num_2);
positivo = ehPositivo(total_geral);
condicao = (positivo && (total_geral < 100.0));
mostraStatus(condicao);
if condicao
{
    print total_geral;
}
;
print false;
}
