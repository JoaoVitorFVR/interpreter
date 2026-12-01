package org.example;

public class Multiplicacao implements InterpretadorExpressao {

    private InterpretadorExpressao esquerda;
    private InterpretadorExpressao direita;

    public Multiplicacao(InterpretadorExpressao elementoEsquerda, InterpretadorExpressao elementoDireita) {
        esquerda = elementoEsquerda;
        direita = elementoDireita;
    }

    public double interpretar() {
        return esquerda.interpretar() * direita.interpretar();
    }
}
