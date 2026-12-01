package org.example;

public class Subtracao implements InterpretadorExpressao {

    private InterpretadorExpressao esquerda;
    private InterpretadorExpressao direita;

    public Subtracao(InterpretadorExpressao elementoEsquerda, InterpretadorExpressao elementoDireita) {
        esquerda = elementoEsquerda;
        direita = elementoDireita;
    }

    public double interpretar() {
        return esquerda.interpretar() - direita.interpretar();
    }
}
