//clarissa gomes donato

import java.util.Scanner;

public class Para5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double nota1, nota2, media, somaClasse = 0;
        int aprovados = 0, exame = 0, reprovados = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.println("Aluno " + i);

            System.out.print("Digite a primeira nota: ");
            nota1 = entrada.nextDouble();

            System.out.print("Digite a segunda nota: ");
            nota2 = entrada.nextDouble();

            media = (nota1 + nota2) / 2;
            somaClasse += media;

            System.out.println("Média do aluno: " + media);

            if (media <= 3) {
                System.out.println("REPROVADO");
                reprovados++;
            } else if (media < 7) {
                System.out.println("EXAME");
                exame++;
            } else {
                System.out.println("APROVADO");
                aprovados++;
            }

            System.out.println("----------------------");
        }

        double mediaClasse = somaClasse / 6;

        System.out.println("Total de aprovados: " + aprovados);
        System.out.println("Total de exame: " + exame);
        System.out.println("Total de reprovados: " + reprovados);
        System.out.println("Média da classe: " + mediaClasse);
    }
}