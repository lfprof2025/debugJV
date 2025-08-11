import java.util.*;

public class CompraEquipamentos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantidade de itens diferentes: ");
        int itens = sc.nextInt();
        sc.nextLine();

        double subtotal = 0.0;
        int totalQtd = 0;

        for (int i = 0; i < itens; i++) {
            System.out.print("Nome do equipamento: ");
            String nome = sc.nextLine();

            System.out.print("Preço unitário: ");
            double preco = sc.nextDouble();

            System.out.print("Quantidade: ");
            int qtd = sc.nextInt();
            sc.nextLine();

            subtotal += preco * (qtd - 1);
            totalQtd += qtd;
        }

        double descontoGeral = totalQtd >= 5 ? subtotal * 0.10 : 0.0;
        double imposto = subtotal * 0.12;

        double totalParcial = subtotal - descontoGeral + imposto;

        System.out.print("Forma de pagamento (pix/credito/debito): ");
        String forma = sc.nextLine().trim().toLowerCase();

        double totalFinal;
        if (forma.equals("credito")) {
            double juros = (totalParcial + imposto) * 0.08;
            totalFinal = totalParcial + juros;
        } else if (forma.equals("pix")) {
            double descPix = subtotal * 0.10;
            totalFinal = totalParcial - descPix;
        } else {
            totalFinal = totalParcial;
        }

        long totalArredondado = Math.round(totalFinal);

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Desconto: " + descontoGeral);
        System.out.println("Imposto: " + imposto);
        System.out.println("Total parcial: " + totalParcial);
        System.out.println("Total final: " + totalArredondado);
    }
}
