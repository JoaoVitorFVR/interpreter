package org.example;

public class Cotacao {
    private double distanciaKm;
    private double taxaBase;

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public double getTaxaBase() {
        return taxaBase;
    }

    public void setTaxaBase(double taxaBase) {
        this.taxaBase = taxaBase;
    }

    public double calcularFrete() {
        return TabelaPrecos.calcularFrete(this.distanciaKm, this.taxaBase);
    }
}
