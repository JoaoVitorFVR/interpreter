package org.example;

public class Divisao implements InterpretadorExpressao {

    private InterpretadorExpressao esquerda;
    private InterpretadorExpressao direita;

    public Divisao(InterpretadorExpressao elementoEsquerda, InterpretadorExpressao elementoDireita) {
        esquerda = elementoEsquerda;
        direita = elementoDireita;
    }

    public double interpretar() {
        double divisor = direita.interpretar();
        if (divisor == 0) {
            throw new ArithmeticException("Divisão por zero");
        }
        return esquerda.interpretar() / divisor;
    }
}
