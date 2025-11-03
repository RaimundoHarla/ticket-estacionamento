package estacionamento;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AppEstacionamento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MaquinaEstacionamento maquina = new MaquinaEstacionamento(5.00);

        int opcao = -1;

        while (opcao != 0) {
            try {
                System.out.println("\n==============================");
                System.out.println("         MENU PRINCIPAL");
                System.out.println("==============================");
                System.out.println("1 - Emitir ticket");
                System.out.println("2 - Pagar ticket");
                System.out.println("3 - Consultar saldo");
                System.out.println("4 - Listar tickets");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");

                opcao = sc.nextInt();
                System.out.println();

                switch (opcao) {
                    case 1:
                        Ticket novo = maquina.emitirTicket();
                        System.out.println("Ticket emitido com sucesso!");
                        System.out.println(novo);
                        break;

                    case 2:
                        System.out.print("Digite o número do ticket que deseja pagar: ");
                        int numero = sc.nextInt();
                        boolean sucesso = maquina.pagarTicket(numero);
                        if (sucesso) {
                            System.out.println("Pagamento realizado com sucesso!");
                        } else {
                            System.out.println("Não foi possível realizar o pagamento.");
                        }
                        break;

                    case 3:
                        System.out.printf("Saldo atual arrecadado: R$ %.2f%n", maquina.getSaldo());
                        break;

                    case 4:
                        System.out.println("Lista de tickets:");
                        maquina.listarTickets();
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema... Até logo!");
                        break;

                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                        break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Por favor, digite apenas números.");
                sc.nextLine();
            }
        }

        sc.close();
    }
}
