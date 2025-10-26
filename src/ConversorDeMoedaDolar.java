public class ConversorDeMoedaDolar implements ConversaoFinanceira {
    private static final double TAXA_CAMBIO_DOLAR = 5.60;

    @Override
    public double converterParaReal(double valorMoeda) {
        return valorMoeda * TAXA_CAMBIO_DOLAR;
    }


}
