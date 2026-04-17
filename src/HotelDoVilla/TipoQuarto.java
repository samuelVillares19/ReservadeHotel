package HotelDoVilla;

public enum TipoQuarto {
    BRONZE(180.00),
    PRATA(220.00),
    OURO(260.00),
    DIAMANTE(310.00);

    private final double valorDiaria;

    TipoQuarto(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }
}


