package HotelDoVilla;

import java.util.Scanner;

public class Hotel {
    private Reserva[] reservas;
    private int contador;
    private final int capacidade = 10;

    public Hotel() {
        reservas = new Reserva[capacidade];
        contador = 0;
    }

    public void cadastrarReserva(Scanner sc) {
        if (contador >= capacidade) {
            System.out.println("Não há vagas disponíveis.");
            return;
        }

        System.out.print("Nome do hóspede: ");
        String nome = sc.nextLine();

        System.out.print("CPF do hóspede: ");
        String cpf = sc.nextLine();

        System.out.println("Tipo do quarto (BRONZE, PRATA, OURO, DIAMANTE): ");
        String tipoStr = sc.nextLine().toUpperCase();
        TipoQuarto tipo = TipoQuarto.valueOf(tipoStr);

        System.out.print("Número de dias da estadia: ");
        int dias = sc.nextInt();
        sc.nextLine();

        Reserva nova = new Reserva(nome, cpf, tipo, dias);
        reservas[contador] = nova;
        contador++;

        System.out.println("Reserva cadastrada com sucesso!");
    }

    public void listarReservas() {
        if (contador == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }
        for (int i = 0; i < contador; i++) {
            System.out.println(reservas[i]);
        }
    }

    public void buscarPorNome(String nome) {
        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            if (reservas[i].getNomeHospede().toLowerCase().contains(nome.toLowerCase())) {
                System.out.println(reservas[i]);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Nenhuma reserva encontrada para o nome informado.");
        }
    }

    public void buscarPorCpf(String cpf) {
        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            if (reservas[i].getCpfHospede().equals(cpf)) {
                System.out.println(reservas[i]);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Nenhuma reserva encontrada para o CPF informado.");
        }
    }

    public void ordenarPorDias() {
        for (int i = 0; i < contador - 1; i++) {
            for (int j = i + 1; j < contador; j++) {
                if (reservas[i].getNumerosDeDias() < reservas[j].getNumerosDeDias()) {
                    Reserva temp = reservas[i];
                    reservas[i] = reservas[j];
                    reservas[j] = temp;
                }
            }
        }
        System.out.println("\nReservas ordenadas por número de dias (decrescente).");
    }
}


