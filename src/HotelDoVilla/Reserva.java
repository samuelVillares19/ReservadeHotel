package HotelDoVilla;

public class Reserva {
    private String nomeHospede;
    private String cpfHospede;
    private TipoQuarto tipoDoQuarto;
    private int numerosDeDias;
    private double valorTotalReserva;

    public Reserva(String nomeHospede, String cpfHospede, TipoQuarto tipoDoQuarto, int numerosDeDias) {
        this.nomeHospede = nomeHospede;
        this.cpfHospede = cpfHospede;
        this.tipoDoQuarto = tipoDoQuarto;
        this.numerosDeDias = numerosDeDias;
        calcularValorTotal();
    }

    public String getNomeHospede() { return nomeHospede; }
    public String getCpfHospede() { return cpfHospede; }
    public TipoQuarto getTipoDoQuarto() { return tipoDoQuarto; }
    public int getNumerosDeDias() { return numerosDeDias; }
    public double getValorTotalReserva() { return valorTotalReserva; }

    private void calcularValorTotal() {
        if (tipoDoQuarto != null && numerosDeDias > 0) {
            this.valorTotalReserva = numerosDeDias * tipoDoQuarto.getValorDiaria();
        }
    }

    @Override
    public String toString() {
        return "Hospede: " + nomeHospede +
                ", CPF: " + cpfHospede +
                ", Quarto: " + tipoDoQuarto +
                ", Dias: " + numerosDeDias +
                ", Valor Total: R$ " + valorTotalReserva;
    }
}


