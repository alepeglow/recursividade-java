package br.com.alessandra;

public class Fibonacci {

    public static int fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci não é definido para números negativos.");
        }

        if (n == 0) return 0;
        if (n == 1) return 1;

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        System.out.println("Fibonacci de 5: " + fibonacci(5));
    }

}

