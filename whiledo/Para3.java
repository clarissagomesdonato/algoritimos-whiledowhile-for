//clarissa gomes donato

import java.util.Scanner;

public class Para3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numero;

        System.out.print("Digite um número: ");
        numero = entrada.nextInt();

        System.out.print("Sequência: ");

        for (int i = 1; i <= numero; i++) {
            System.out.print(i + " ");
        }
    }
}