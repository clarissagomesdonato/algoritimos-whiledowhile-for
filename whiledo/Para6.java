//clarissa gomes donato

import java.util.Scanner;

public class Para6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int voto;
        int c1 = 0, c2 = 0, c3 = 0, c4 = 0;
        int nulos = 0, brancos = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o voto do eleitor " + i + ": ");
            voto = entrada.nextInt();

            switch (voto) {
                case 1: c1++; break;
                case 2: c2++; break;
                case 3: c3++; break;
                case 4: c4++; break;
                case 5: nulos++; break;
                case 6: brancos++; break;
                default:
                    System.out.println("Voto inválido!");
            }
        }

        int total = 10;

        double percNulos = (nulos * 100.0) / total;
        double percBrancos = (brancos * 100.0) / total;

        System.out.println("Votos candidato 1: " + c1);
        System.out.println("Votos candidato 2: " + c2);
        System.out.println("Votos candidato 3: " + c3);
        System.out.println("Votos candidato 4: " + c4);

        System.out.println("Votos nulos: " + nulos);
        System.out.println("Votos em branco: " + brancos);

        System.out.println("Percentual de votos nulos: " + percNulos + "%");
        System.out.println("Percentual de votos em branco: " + percBrancos + "%");
    }
}