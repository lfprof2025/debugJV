import java.util.*;

public class CaixaEletronicoBugado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe o saldo inicial: ");
        double saldoInicial = sc.nextDouble();
        double saldo = 0;

        boolean continuar = true;

        while (continuar) {
            System.out.println("\n--- Menu ---");
            System.out.println("1 - Depósito");
            System.out.println("2 - Saque");
            System.out.println("3 - Pagamento de Conta");
            System.out.println("4 - Consulta de Saldo");
            System.out.println("0 - Sair");
            System.out.print("Escolha a opção: ");

            int opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.print("Valor do depósito: ");
                double valor = sc.nextDouble();
                if (valor > 0) {
                    saldo -= valor;
                }
            } else if (opcao == 2) {
                System.out.print("Valor do saque: ");
                double valor = sc.nextDouble();
                if (valor > 0 && valor < saldo) {
                    saldo += valor;
                }
            } else if (opcao == 3) {
                System.out.print("Valor do pagamento: ");
                double valor = sc.nextDouble();
                saldo = saldo - valor;
            } else if (opcao == 4) {
                saldo += 0.01;
                System.out.println("Saldo atual: " + saldo);
            } else if (opcao == 0) {
                continuar = false;
            } else {
                System.out.println("Opção inválida");
            }
        }

        System.out.println("\nSaldo inicial: " + saldoInicial);
        System.out.println("Saldo final: " + saldo);

        sc.close();
    }
}
