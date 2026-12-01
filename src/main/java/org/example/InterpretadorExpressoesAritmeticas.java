package org.example;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class InterpretadorExpressoesAritmeticas implements InterpretadorExpressao {

    private InterpretadorExpressao interpretadorInicial;

    public InterpretadorExpressoesAritmeticas(String contexto) {

        if (contexto == null || contexto.trim().isEmpty()) {
            throw new IllegalArgumentException("Expressão inválida");
        }

        Stack<InterpretadorExpressao> pilhaInterpretadores = new Stack<>();
        List<String> elementos = Arrays.asList(contexto.trim().split("\\s+"));
        Iterator<String> iterator = elementos.iterator();

        while (iterator.hasNext()) {
            String elemento = iterator.next();
            if (ehNumero(elemento)) {
                pilhaInterpretadores.push(new Numero(Double.parseDouble(elemento)));
            } else if (ehOperador(elemento)) {
                if (!iterator.hasNext() || pilhaInterpretadores.isEmpty())
                    throw new IllegalArgumentException("Expressão inválida");
                String proximo = iterator.next();
                if (!ehNumero(proximo)) {
                    if (ehOperador(proximo))
                        throw new IllegalArgumentException("Expressão inválida");
                    throw new IllegalArgumentException("Expressão com elemento inválido");
                }
                InterpretadorExpressao elementoEsquerda = pilhaInterpretadores.pop();
                InterpretadorExpressao elementoDireita = new Numero(Double.parseDouble(proximo));
                pilhaInterpretadores.push(criarOperacao(elemento, elementoEsquerda, elementoDireita));
            } else {
                throw new IllegalArgumentException("Expressão com elemento inválido");
            }
        }
        if (pilhaInterpretadores.size() != 1) {
            throw new IllegalArgumentException("Expressão inválida");
        }
        interpretadorInicial = pilhaInterpretadores.pop();
    }

    private boolean ehNumero(String elemento) {
        return elemento.matches("\\d+(\\.\\d*)?");
    }

    private boolean ehOperador(String elemento) {
        return elemento.equals("+") || elemento.equals("-") || elemento.equals("*") || elemento.equals("/");
    }

    private InterpretadorExpressao criarOperacao(String operador, InterpretadorExpressao esquerda, InterpretadorExpressao direita) {
        if (operador.equals("+")) {
            return new Adicao(esquerda, direita);
        } else if (operador.equals("-")) {
            return new Subtracao(esquerda, direita);
        } else if (operador.equals("*")) {
            return new Multiplicacao(esquerda, direita);
        }
        return new Divisao(esquerda, direita);
    }

    public double interpretar() {
        return interpretadorInicial.interpretar();
    }
}
