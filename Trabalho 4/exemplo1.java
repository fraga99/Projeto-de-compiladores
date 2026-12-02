// Codigo Java gerado pelo compilador MiniKotlin a partir de exemplo1.kt
public class exemplo1 {

    static java.util.Scanner _in = new java.util.Scanner(System.in).useLocale(java.util.Locale.US);

    public static void main(String[] _args) {
        float n = 0.0f;
        float i = 0.0f;
        boolean par = false;
        n = _in.nextFloat();
        System.out.println(fatorial(n));
        i = 0.0f;
        while (i < n) {
            System.out.println(fib(i));
            i = i + 1.0f;
        }
        par = ehPar(n);
        if (par) {
            System.out.println(true);
        }
        if ((n > 3.0f) && (par == false)) {
            System.out.println(media(n, 10.0f));
        }
        imprimeDobro(n);
    }

    static float fatorial(float n) {
        float r = 0.0f;
        r = 1.0f;
        if (n > 1.0f) {
            r = n * fatorial(n - 1.0f);
        }
        return r;
    }

    static float fib(float k) {
        float r = 0.0f;
        r = k;
        if (k > 1.0f) {
            r = fib(k - 1.0f) + fib(k - 2.0f);
        }
        return r;
    }

    static boolean ehPar(float x) {
        boolean resposta = false;
        while (x > 1.0f) {
            x = x - 2.0f;
        }
        resposta = x == 0.0f;
        return resposta;
    }

    static float media(float a, float b) {
        return (a + b) / 2.0f;
    }

    static void imprimeDobro(float v) {
        System.out.println(v * 2.0f);
    }
}
