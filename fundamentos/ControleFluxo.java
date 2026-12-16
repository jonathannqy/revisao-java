package fundamentos;
import java.util.Scanner;

public class ControleFluxo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Simular parcelas");
            System.out.println("2 - Validador de frete");
            System.out.println("0 - Sair");
            System.out.print("Selecione uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Informe o preço total: ");
                    double valorTotal = scanner.nextDouble();

                    System.out.print("Informe o valor mínimo por parcela: ");
                    double valorMinimo = scanner.nextDouble();

                    for (int i = 1; i <= 12; i++) {
                        double valorParcela = valorTotal / i;

                        if (valorParcela < valorMinimo) {
                            break;
                        }

                        System.out.println(i + "x de R$ " + String.format("%.2f", valorParcela));
                    }
                    break;

                case 2:
                    System.out.print("Informe o valor da compra: ");
                    double valorCompra = scanner.nextDouble();

                    String validador = valorCompra >= 150 ? "Frete grátis" : "Frete: R$ 20,00";
                    System.out.println(validador);
                    break;

                case 0:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        }

        scanner.close();
    }
}