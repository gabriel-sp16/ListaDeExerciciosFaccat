package Faccat;

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        int totalEleitores, votosBrancos, votosNulos, votosValidos;
        float percBrancos, percNulos, percValidos;

        System.out.println("Digite o numero total de eleitores do municipio: ");
        totalEleitores = entradaDeDados.nextInt();

        System.out.println("Digite o numero de votos brancos: ");
        votosBrancos = entradaDeDados.nextInt();

        System.out.println("Digite o numero de votos nulos: ");
        votosNulos = entradaDeDados.nextInt();

        System.out.println("Digite o numero de votos validos: ");
        votosValidos = entradaDeDados.nextInt();

        percBrancos = (votosBrancos * 100f) / totalEleitores;
        percNulos = (votosNulos * 100f) / totalEleitores;
        percValidos = (votosValidos * 100f) / totalEleitores;

        System.out.println("Percentual de votos brancos: " + percBrancos + "%");
        System.out.println("Percentual de votos nulos: " + percNulos + "%");
        System.out.println("Percentual de votos validos: " + percValidos + "%");

        entradaDeDados.close();
    }
}
