public  class ConversorDeMoedaEuro implements ConversaoFinanceira {
    private static final double TAXA_CAMBIO_EURO = 6.10;

    @Override
    public double converterParaReal(double valorMoeda) {
        return valorMoeda * TAXA_CAMBIO_EURO;
    }
}