import java.util.Scanner;

public class Exercicio_03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int n1 = teclado.nextInt();

        System.out.print("Digite o segundo número: ");
        int n2 = teclado.nextInt();

        System.out.print("Digite o terceiro número: ");
        int n3 = teclado.nextInt();

        int resultado = calcularSoma(n1, n2, n3);

        System.out.println("A soma dos três números é: " + resultado);

        teclado.close();
    }

    public static int calcularSoma(int a, int b, int c) {
        return a + b + c;
    }
}