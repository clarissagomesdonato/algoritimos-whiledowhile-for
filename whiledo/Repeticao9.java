//clarissa gomes donato

import  java.util.Scanner;
   
public class Repeticao9 {
    public static void main(String[] args) {

         Scanner entrada = new Scanner(System.in);

        int codigo, quantidade;
        char continuar;
        double preco = 0, totalGeral = 0, totalProduto;

        do {
            System.out.println("Cardápio:");
            System.out.println("100 - Cachorro quente (1,20)");
            System.out.println("101 - Bauru Simples (1,30)");
            System.out.println("102 - Bauru com ovo (1,50)");
            System.out.println("103 - Hambúrguer (1,20)");
            System.out.println("104 - Cheeseburguer (1,30)");
            System.out.println("105 - Refrigerante (1,00)");

            System.out.print("Digite o código do produto: ");
            codigo = entrada.nextInt();

            System.out.print("Digite a quantidade: ");
            quantidade = entrada.nextInt();

            switch (codigo) {
                case 100:
                    preco = 1.20;
                    break;
                case 101:
                    preco = 1.30;
                    break;
                case 102:
                    preco = 1.50;
                    break;
                case 103:
                    preco = 1.20;
                    break;
                case 104:
                    preco = 1.30;
                    break;
                case 105:
                    preco = 1.00;
                    break;
                default:
                    System.out.println("Código inválido!");
                    preco = 0;
            }

            totalProduto = preco * quantidade;
            totalGeral += totalProduto;

            System.out.println("Total deste produto: R$ " + totalProduto);

            System.out.print("Deseja continuar comprando? (S/N): ");
            continuar = entrada.next().charAt(0);

        } while (continuar == 'S' || continuar == 's');

        System.out.println("Valor total da compra: R$ " + totalGeral);

    }
}
