package org.example;

public class TabelaPrecos {

    public static final String FORMULA_PADRAO = "distanciaKm * 2 + taxaBase";

    public static String formula = FORMULA_PADRAO;

    public static double calcularFrete(double distanciaKm, double taxaBase) {
        String expressao;
        expressao = formula.replace("distanciaKm", Double.toString(distanciaKm));
        expressao = expressao.replace("taxaBase", Double.toString(taxaBase));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
