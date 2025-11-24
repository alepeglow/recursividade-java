package br.com.alessandra;

public class SomaPares {

    // soma dos números pares de 1 até x (inclusive)
    public static int somaPares(int x) {

        // 🚫 regra de segurança: se x for negativo, não faz sentido
        if (x < 0) {
            throw new IllegalArgumentException("x deve ser um inteiro positivo ou zero");
        }

        // 🧱 caso base: se x é 0 ou 1, não há pares positivos no intervalo [1..x]
        if (x == 0 || x == 1) {
            return 0;
        }

        // 🔁 se x for par, somo ele + recursão pulando para o próximo par menor
        if (x % 2 == 0) {
            return x + somaPares(x - 2);
        }

        // 🔁 se x for ímpar, apenas ignoro ele e desço para x - 1
        return somaPares(x - 1);
    }
    public static void main(String[] args) {
        int x = 6; // apenas para teste
        int resultado = somaPares(x);
        System.out.println("Soma dos pares até " + x + " = " + resultado);
    }

}

