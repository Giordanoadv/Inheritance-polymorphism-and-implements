public class Principal {
    public static void main(String[] args) {
        ConversaoFinanceira conversorDolar = new ConversorDeMoedaDolar();
        ConversaoFinanceira conversorEuro = new ConversorDeMoedaEuro();

        double valorEmDolar = 100.0;
        double valorEmEuro = 100.0;

        System.out.printf("US$ %.2f equivalem a R$ %.2f%n",
                valorEmDolar, conversorDolar.converterParaReal(valorEmDolar));

        System.out.printf("€ %.2f equivalem a R$ %.2f%n",
                valorEmEuro, conversorEuro.converterParaReal(valorEmEuro));
    }
}