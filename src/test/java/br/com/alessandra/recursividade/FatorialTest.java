package br.com.alessandra.recursividade;

import br.com.alessandra.Fatorial;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FatorialTest {

    // 🔹 teste simples (um único valor)
    @Test
    void deveCalcularFatorialDeTres() {
        Fatorial fatorial = new Fatorial();

        long resultado = fatorial.calcularFatorial(3);

        assertEquals(6L, resultado); // 3! = 6
    }

    // 🔹 teste parametrizado: vários casos na mesma função
    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "3, 6",
            "5, 120",
            "6, 720"
    })
    void deveCalcularFatorialParaVariosValores(int n, long esperado) {
        Fatorial fatorial = new Fatorial();

        long resultado = fatorial.calcularFatorial(n);

        assertEquals(esperado, resultado);
    }

    // 🔹 teste de erro: número negativo deve lançar exceção
    @Test
    void deveLancarExcecaoParaNumeroNegativo() {
        Fatorial fatorial = new Fatorial();

        assertThrows(IllegalArgumentException.class,
                () -> fatorial.calcularFatorial(-1));
    }
}
