package ConversorTemperatura;

public class ConversorTemperatura {
    private double valorC;
    private double valorK;
    private double valorF;

    //Métodos Getters
    public double getValorC() { return this.valorC; }
    public double getValorK() { return this.valorK; }
    public double getValorF() { return this.valorF; }

    //Métodos Setters
    public void setValorC (double valorC) {
        this.valorC = valorC;
    }

    //Metodos
    public void conversorCK() {
        ValorK = valorC + 273.15;
    }

}
