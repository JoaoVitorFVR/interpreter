package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterpretadorExpressaoTest {

    @Test
    void deveCalcularExpressaoSoma() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("6 + 2");
        assertEquals(8.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoSubtracao() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("6 - 2");
        assertEquals(4.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoMultiplicacao() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("6 * 2");
        assertEquals(12.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoDivisao() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("6 / 2");
        assertEquals(3.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoCombinada() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("10 / 2 * 3 + 1 - 4");
        assertEquals(12.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularNumeroSozinho() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("7");
        assertEquals(7.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularNumerosDecimais() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("2.5 * 2");
        assertEquals(5.0, interpretador.interpretar());
    }

    @Test
    void deveAvaliarDaEsquerdaParaADireitaSemPrecedencia() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("2 + 3 * 4");
        assertEquals(20.0, interpretador.interpretar());
    }

    @Test
    void deveRetonarExcecaoElementoInvalido() {
        try {
            InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("2 ^ 2");
            assertEquals(4.0, interpretador.interpretar());
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Expressão com elemento inválido", e.getMessage());
        }
    }

    @Test
    void deveRetonarExcecaoOperandoInvalido() {
        try {
            new InterpretadorExpressoesAritmeticas("2 + abc");
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Expressão com elemento inválido", e.getMessage());
        }
    }

    @Test
    void deveRetonarExcecaoInvalida() {
        try {
            InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("2 +");
            assertEquals(4.0, interpretador.interpretar());
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }

    @Test
    void deveRetonarExcecaoExpressaoComecandoComOperador() {
        try {
            new InterpretadorExpressoesAritmeticas("+ 2");
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }

    @Test
    void deveRetonarExcecaoOperadoresSeguidos() {
        try {
            new InterpretadorExpressoesAritmeticas("2 + * 3");
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }

    @Test
    void deveRetonarExcecaoNumerosSemOperador() {
        try {
            new InterpretadorExpressoesAritmeticas("2 3");
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }

    @Test
    void deveRetonarExcecaoExpressaoVazia() {
        try {
            new InterpretadorExpressoesAritmeticas("   ");
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }

    @Test
    void deveRetonarExcecaoDivisaoPorZero() {
        try {
            InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("6 / 0");
            interpretador.interpretar();
            fail();
        } catch(ArithmeticException e) {
            assertEquals("Divisão por zero", e.getMessage());
        }
    }

}
