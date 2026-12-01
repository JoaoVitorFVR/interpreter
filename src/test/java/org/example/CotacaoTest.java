package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CotacaoTest {

    @AfterEach
    void restaurarFormula() {
        TabelaPrecos.formula = TabelaPrecos.FORMULA_PADRAO;
    }

    @Test
    void deveCalcularFreteComFormulaPadrao() {
        Cotacao cotacao = new Cotacao();
        cotacao.setDistanciaKm(10.0);
        cotacao.setTaxaBase(5.0);

        assertEquals(25.0, cotacao.calcularFrete());
    }

    @Test
    void deveCalcularFreteComNovaFormula() {
        TabelaPrecos.formula = "distanciaKm * 3 + taxaBase";
        Cotacao cotacao = new Cotacao();
        cotacao.setDistanciaKm(10.0);
        cotacao.setTaxaBase(5.0);

        assertEquals(35.0, cotacao.calcularFrete());
    }

    @Test
    void deveCalcularFreteApenasComATaxaBase() {
        TabelaPrecos.formula = "taxaBase";
        Cotacao cotacao = new Cotacao();
        cotacao.setDistanciaKm(10.0);
        cotacao.setTaxaBase(5.0);

        assertEquals(5.0, cotacao.calcularFrete());
    }

    @Test
    void deveRetornarExcecaoParaFormulaInvalida() {
        TabelaPrecos.formula = "distanciaKm ^ 2";
        Cotacao cotacao = new Cotacao();
        cotacao.setDistanciaKm(10.0);
        cotacao.setTaxaBase(5.0);

        try {
            cotacao.calcularFrete();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão com elemento inválido", e.getMessage());
        }
    }

}
