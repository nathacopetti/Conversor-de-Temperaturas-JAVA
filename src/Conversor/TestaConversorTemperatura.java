package Conversor;

public class TestaConversorTemperatura {
    public static void main(String[] args) {
        ConversorTemperatura conversor = new ConversorTemperatura();

        System.out.println("\nConversor de Temperaturas: ");
        System.out.println("----------------");

        conversor.setValorC(10);
        conversor.conversorS();
        conversor.imprimirConv();

    }
}
