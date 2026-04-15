public class App {

    public static void main(String[] args) {
        int n = 5;

        System.out.println("Resultado Iterativo crescente para n=" + n + ": " + fibIterativo(n));
        System.out.println("Resultado Iterativo decrescente para n=" + n + ": " + fibNaoEquivalente(n));
        System.out.println("Resultado Recursivo para n=" + n + ": " + fibRecursivo(n));
    }

    // 1. ITERATIVO
    // 1. Programa Iterativo
    public static int fibIterativo(int n) {
        if (n <= 1) {
            return n;
        }
        int a = 0;
        int b = 1;
        int temp;
        // Estrutura de repetição explícita
        for (int i = 2; i <= n; i++) {
            temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }

    public static int fibNaoEquivalente(int n) {

        if (n <= 1)
            return n;

        int a = 0, b = 1, t;

        int i = n;

        while (!(i <= 1)) {

            t = a + b;
            a = b;
            b = t;

            i = i - 1;
        }

        return b;
    }

    // 2. RECURSIVO
    public static int fibRecursivo(int n) {
        if (n <= 1)
            return n;
        return fibRecursivo(n - 1) + fibRecursivo(n - 2);
    }
}