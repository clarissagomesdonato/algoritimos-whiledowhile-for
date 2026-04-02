//clarissa gomes donato

import  java.util.Scanner;
   
public class Repeticao8 {
    public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
        
double nota1, nota2, media;
        int i = 1;

        while (i <= 5) {
            System.out.println("Aluno " + i);

            // validação da primeira nota
            do {
                System.out.print("Digite a primeira nota (0 a 10): ");
                nota1 = entrada.nextDouble();
            } while (nota1 < 0 || nota1 > 10);

            // validação da segunda nota
            do {
                System.out.print("Digite a segunda nota (0 a 10): ");
                nota2 = entrada.nextDouble();
            } while (nota2 < 0 || nota2 > 10);

            media = (nota1 + nota2) / 2;

            System.out.println("Média do aluno " + i + " = " + media);
            System.out.println("-------------------------");

            i++;
        }
    }
}
