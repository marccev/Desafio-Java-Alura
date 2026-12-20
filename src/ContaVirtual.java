import java.util.Scanner;

public class ContaVirtual {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int escolha = 0;
        double saldo = 1500.0;

        System.out.println("********************************");
        System.out.println("Dados iniciais do Cliente:");
        System.out.println("Nome:           Marcus Everardo");
        System.out.println("Tipo de conta:   Corrente");
        System.out.println("Saldo inicial: R$" + saldo);
        System.out.println("\n********************************");


        while (escolha != 4) {
            System.out.println("BEM-VINDO!");
            System.out.println("---------MENU-----------");
            System.out.println("Digite sua opção!");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Transferir saldo");
            System.out.println("3 - Receber saldo");
            System.out.println("4 - Sair");
            System.out.println("\nDigite aqui: ");
            escolha = leitura.nextInt();

            if (escolha == 1) {
                System.out.println("Saldo: " + saldo);
            } else if (escolha == 2) {
                System.out.println("Informe o valor a transferir: ");
                double valor = leitura.nextDouble();
                if (valor > saldo) {
                    System.out.println("Saldo insuficiente!");
                } else {
                    saldo -= valor;
                    System.out.println("Saldo atualizado: " + saldo);
                }
            } else if (escolha == 3) {
                System.out.println("Valor recebido: ");
                double valor = leitura.nextDouble();
                saldo += valor;
                System.out.println("Novo saldo: " + saldo);
            } else if (escolha != 4) {
                System.out.println("Opção Invalida!");
            }
        }
    }
}
