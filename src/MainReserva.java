import HotelDoVilla.Hotel;
import java.util.Scanner;

public class MainReserva {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        int opcao;
        do {
            System.out.println("\n--- Sistema de Reservas ---");
            System.out.println("1 - Cadastrar nova reserva");
            System.out.println("2 - Listar reservas");
            System.out.println("3 - Buscar reserva por nome");
            System.out.println("4 - Buscar reserva por CPF");
            System.out.println("5 - Ordenar reservas por número de dias (decrescente)");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    hotel.cadastrarReserva(sc);
                    break;
                case 2:
                    hotel.listarReservas();
                    break;
                case 3:
                    System.out.print("Digite o nome para busca: ");
                    String nome = sc.nextLine();
                    hotel.buscarPorNome(nome);
                    break;
                case 4:
                    System.out.print("Digite o CPF para busca: ");
                    String cpf = sc.nextLine();
                    hotel.buscarPorCpf(cpf);
                    break;
                case 5:
                    hotel.ordenarPorDias();
                    hotel.listarReservas();
                    break;
                case 6:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 6);

        sc.close();
    }
}



