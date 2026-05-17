package Conversor;

public class ConversorTemperatura {
    private double valorC;
    private double valorK;
    private double valorF;

    //Métodos Getters
    public double getValorC() {
        return this.valorC;
    }

    public double getValorK() {
        return this.valorK;
    }

    public double getValorF() {
        return this.valorF;
    }

    //Métodos Setters
    public void setValorC(double valorC) {
        this.valorC = valorC;
    }

    //Metodo para Converter Celsius para Kelvin
    public void conversorCK() {
        this.valorK = this.valorC + 273.15;
    }

    //Metodo para Converter Celsius para Fahreinheit
    public void conversorCF() {
        this.valorF = (this.valorC * 9 / 5) + 32;
    }

    //Metodo para Converter Simultaneamente
    //Lembrete: sempre que quiser que um metodo funcione preciso chama-lo no main
    public void conversorS() {
        conversorCF();
        conversorCK();
    }

    //Metodo de Impressão dos valores em Celsius, Kelvin e Fahreinheit
    public void imprimirConv() {
        System.out.printf("Valor em Celsius: %.2f\nValor em Kelvin: %.2f\nValor em Fahrenheit: %.2f\n", valorC, valorK, valorF);
    }
}
