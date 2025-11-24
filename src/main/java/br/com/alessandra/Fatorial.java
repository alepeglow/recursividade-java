package br.com.alessandra;

public class Fatorial {

    public long calcularFatorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Não existe fatorial de número negativo");
        }
        if (n == 0 || n == 1) {
            return 1L;
        }
        return n * calcularFatorial(n - 1);
    }

    // 🔹 método apenas para permitir clicar em "Run"
    public static void main(String[] args) {
        Fatorial f = new Fatorial();
        System.out.println("Fatorial de 5 = " + f.calcularFatorial(5));
    }
}
