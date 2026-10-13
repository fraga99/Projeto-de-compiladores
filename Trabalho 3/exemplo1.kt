fun main ()
{
var x : Float;
var y : Float;
var resultado : Float;
var ehMaior : Boolean;
var ehIgual : Boolean;
var condicao : Boolean;
x = readFloat();
y = 3.5;
resultado = ((x + y) * (x - y));
resultado = (resultado / 2.0);
ehMaior = (x > y);
ehIgual = (x == y);
condicao = (ehMaior || ehIgual);
if condicao
{
    print resultado;
};
while (resultado > 0)
{
    resultado = (resultado - 1);
};
ehIgual = false;
print ehIgual;
}
