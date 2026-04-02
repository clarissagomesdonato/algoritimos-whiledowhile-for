//clarissa gomes donato

import  java.util.Scanner;
   
public class Repeticao7 {
    public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);

        double altura, peso, imc;
        int contador = 0;

        int i = 1;

        while (i <= 10) {
            System.out.println("Pessoa " + i);

            System.out.print("Digite o peso: ");
            peso = entrada.nextDouble();

            System.out.print("Digite a altura: ");
            altura = entrada.nextDouble();

            imc = peso / (altura * altura);

            if (imc >= 18.5 && imc <= 24.9) {
                contador++;
            }

            i++;
        }

        System.out.println("Quantidade de pessoas com IMC normal: " + contador);
    }
}