package Faccat;

import java.util.Scanner;

public class Exercicio26 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        int quantidadeAtual, quantidadeMaxima, quantidadeMinima;
        float quantidadeMedia;

        System.out.println("Digite a quantidade atual em estoque: ");
        quantidadeAtual = entradaDeDados.nextInt();

        System.out.println("Digite a quantidade maxima em estoque: ");
        quantidadeMaxima = entradaDeDados.nextInt();

        System.out.println("Digite a quantidade minima em estoque: ");
        quantidadeMinima = entradaDeDados.nextInt();

        quantidadeMedia = (quantidadeMaxima + quantidadeMinima) / 2f;

        System.out.println("A quantidade media e: " + quantidadeMedia);

        if (quantidadeAtual >= quantidadeMedia) {
            System.out.println("Nao efetuar compra");
        } else {
            System.out.println("Efetuar compra");
        }

        entradaDeDados.close();
    }
}