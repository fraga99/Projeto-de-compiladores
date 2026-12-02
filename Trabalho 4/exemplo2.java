// Codigo Java gerado pelo compilador MiniKotlin a partir de exemplo2.kt
public class exemplo2 {

    static java.util.Scanner _in = new java.util.Scanner(System.in).useLocale(java.util.Locale.US);

    public static void main(String[] _args) {
        float limite = 0.0f;
        float i = 0.0f;
        float qtd = 0.0f;
        boolean ehP = false;
        boolean pequeno = false;
        limite = _in.nextFloat();
        i = 2.0f;
        qtd = 0.0f;
        while (i < (limite + 1.0f)) {
            ehP = primo(i);
            if (ehP) {
                System.out.println(i);
                qtd = qtd + 1.0f;
            }
            i = i + 1.0f;
        }
        System.out.println(qtd);
        pequeno = (qtd < 15.0f) || false;
        informa(pequeno);
        informa(qtd > 100.0f);
        System.out.println(limite - 0.1f);
    }

    static float resto(float a, float b) {
        while (a > (b - 1.0f)) {
            a = a - b;
        }
        return a;
    }

    static boolean primo(float n) {
        float d = 0.0f;
        boolean r = false;
        d = 2.0f;
        r = true;
        while ((d * d) < (n + 1.0f)) {
            if (resto(n, d) == 0.0f) {
                r = false;
            }
            d = d + 1.0f;
        }
        return r;
    }

    static void informa(boolean achou) {
        if (achou) {
            System.out.println(true);
        }
        if (achou == false) {
            System.out.println(false);
        }
    }
}
