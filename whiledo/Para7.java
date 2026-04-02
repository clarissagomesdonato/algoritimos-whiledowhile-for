import java.util.Scanner;

public class Para7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int idade;
        double altura, peso;

        int maiores50 = 0;
        int entre10e20 = 0;
        double somaAlturas = 0;

        int abaixo40kg = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i);

            System.out.print("Digite a idade: ");
            idade = entrada.nextInt();

            System.out.print("Digite a altura: ");
            altura = entrada.nextDouble();

            System.out.print("Digite o peso: ");
            peso = entrada.nextDouble();

            // a) maiores de 50
            if (idade > 50) {
                maiores50++;
            }

            // b) média das alturas (10 a 20 anos)
            if (idade >= 10 && idade <= 20) {
                somaAlturas += altura;
                entre10e20++;
            }

            // c) peso inferior a 40kg
            if (peso < 40) {
                abaixo40kg++;
            }
        }

        double mediaAlturas = 0;
        if (entre10e20 > 0) {
            mediaAlturas = somaAlturas / entre10e20;
        }

        double percentualAbaixo40 = (abaixo40kg * 100.0) / 10;

        System.out.println("Quantidade de pessoas maiores de 50 anos: " + maiores50);

        if (entre10e20 > 0) {
            System.out.println("Média das alturas (10 a 20 anos): " + mediaAlturas);
        } else {
            System.out.println("Não há pessoas entre 10 e 20 anos.");
        }

        System.out.println("Percentual de pessoas com menos de 40kg: " + percentualAbaixo40 + "%");
    }
}