//clarissa gomes donato

import java.util.Scanner;

public class Repeticao3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numero;
        int valor = 1;

        System.out.print("Digite um número: ");
        numero = entrada.nextInt();

        while (valor <= numero) {
            System.out.print(valor + " ");
            valor = valor * 2;
        }
    }
}