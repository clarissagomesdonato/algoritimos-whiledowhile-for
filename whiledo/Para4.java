//clarissa gomes donato

import java.util.Scanner;

public class Para4 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int idade;
        double altura;

        double somaAlturas = 0;
        int quantidade = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i);

            System.out.print("Digite a idade: ");
            idade = entrada.nextInt();

            System.out.print("Digite a altura: ");
            altura = entrada.nextDouble();

            if (idade > 50) {
                somaAlturas += altura;
                quantidade++;
            }
        }

        if (quantidade > 0) {
            double media = somaAlturas / quantidade;
            System.out.println("Média das alturas das pessoas com mais de 50 anos: " + media);
        } else {
            System.out.println("Não há pessoas com mais de 50 anos.");
        }
    }
}