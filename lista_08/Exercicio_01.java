import java.util.Scanner;

public class Exercicio_01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o valor de n: ");
        int n = teclado.nextInt();

        imprimirSequencia(n);

        teclado.close();
    }

    public static void imprimirSequencia(int n) {
        for (int i = 1; i <= n; i++) {
            String linha = "";
            for (int j = 1; j <= i; j++) {
                linha += i + " ";
            }
            System.out.println(linha.trim());
        }
    }
}