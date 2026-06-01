import java.util.Scanner;

public class Exercicio_02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o valor de n: ");
        int n = teclado.nextInt();

        imprimirSequenciaCrescente(n);

        teclado.close();
    }

    public static void imprimirSequenciaCrescente(int n) {
        for (int i = 1; i <= n; i++) {
            String linha = "";
            for (int j = 1; j <= i; j++) {
                linha += j + " ";
            }
            System.out.println(linha.trim());
        }
    }
}