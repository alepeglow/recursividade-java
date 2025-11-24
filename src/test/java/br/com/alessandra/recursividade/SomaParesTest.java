package br.com.alessandra.recursividade;

import br.com.alessandra.SomaPares;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SomaParesTest {

    // 🔹 teste simples com um valor específico
    @Test
    void deveSomarParesAteSeis() {
        int resultado = SomaPares.somaPares(6);
        // pares: 2 + 4 + 6 = 12
        assertEquals(12, resultado);
    }

    // 🔹 teste simples para zero
    @Test
    void deveRetornarZeroQuandoXForZero() {
        int resultado = SomaPares.somaPares(0);
        assertEquals(0, resultado);
    }

    // 🔹 teste simples para 1
    @Test
    void deveRetornarZeroQuandoXForUm() {
        int resultado = SomaPares.somaPares(1);
        assertEquals(0, resultado);
    }

    // 🔹 teste parametrizado com vários valores de x
    @ParameterizedTest
    @CsvSource({
            "2, 2",    // 2
            "3, 2",    // 2
            "4, 6",    // 2 + 4
            "5, 6",    // 2 + 4
            "6, 12",   // 2 + 4 + 6
            "7, 12",   // 2 + 4 + 6
            "10, 30"   // 2 + 4 + 6 + 8 + 10
    })
    void deveSomarParesParaVariosValores(int x, int esperado) {
        int resultado = SomaPares.somaPares(x);
        assertEquals(esperado, resultado);
    }

    // 🔹 teste de erro para número negativo
    @Test
    void deveLancarExcecaoQuandoNumeroForNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> SomaPares.somaPares(-5));
    }
}
