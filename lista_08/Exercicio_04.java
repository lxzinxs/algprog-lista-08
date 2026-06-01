import java.util.Scanner;

public class Exercicio_04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = teclado.nextInt();

        char resultado = verificarSinal(numero);

        System.out.println("Resultado: " + resultado);

        teclado.close();
    }

    public static char verificarSinal(int numero) {
        if (numero > 0) {
            return 'P';
        } else {
            return 'N';
        }
    }
}