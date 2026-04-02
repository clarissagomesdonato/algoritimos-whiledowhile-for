//clarissa gomes donato

import  java.util.Scanner;
   
public class Repeticao6 {
    public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);

        int numero;
        int menor;

        System.out.print("Digite um número: ");
        numero = entrada.nextInt();
        menor = numero;

        int i = 1;

        while (i < 10) {
            System.out.print("Digite um número: ");
            numero = entrada.nextInt();

            if (numero < menor) {
                menor = numero;
            }

            i++;
        }

        System.out.println("O menor número é: " + menor);
    }
}