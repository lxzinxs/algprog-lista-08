import java.util.Scanner;

public class Exercicio_06 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int continuar = 1;
        while (continuar == 1) {
            System.out.print("Digite as horas (0 a 23): ");
            int hora = teclado.nextInt();

            System.out.print("Digite os minutos (0 a 59): ");
            int minuto = teclado.nextInt();

            char[] periodo = new char[1];
            int horaConvertida = converterHoras(hora, periodo);

            exibirResultado(horaConvertida, minuto, periodo[0]);

            System.out.print("\nDeseja converter outro horário? (1-Sim / 0-Não): ");
            continuar = teclado.nextInt();
            System.out.println();
        }

        System.out.println("Programa encerrado.");
        teclado.close();
    }

    public static int converterHoras(int hora, char[] periodo) {
        if (hora >= 12) {
            periodo[0] = 'P';
            if (hora > 12) {
                return hora - 12;
            }
            return 12;
        } else {
            periodo[0] = 'A';
            if (hora == 0) {
                return 12;
            }
            return hora;
        }
    }

    public static void exibirResultado(int hora, int minuto, char periodo) {
        String sufixo = periodo == 'P' ? "P.M." : "A.M.";
        System.out.printf("Horário convertido: %d:%02d %s\n", hora, minuto, sufixo);
    }
}