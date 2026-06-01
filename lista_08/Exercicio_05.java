import java.util.Scanner;

public class Exercicio_05 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o custo do item (antes do imposto): ");
        double custo = teclado.nextDouble();

        System.out.print("Digite a taxa de imposto (em porcentagem): ");
        double taxaImposto = teclado.nextDouble();

        custo = somaImposto(taxaImposto, custo);

        System.out.printf("O valor do custo com imposto incluso é: R$ %.2f\n", custo);

        teclado.close();
    }

    public static double somaImposto(double taxaImposto, double custo) {
        double valorImposto = custo * (taxaImposto / 100);
        return custo + valorImposto;
    }
}