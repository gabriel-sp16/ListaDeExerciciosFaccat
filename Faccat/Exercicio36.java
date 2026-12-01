package Faccat;

import java.util.Scanner;

public class Exercicio36 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int homem01, homem02, mulher01, mulher2;
        int homemVelho, homemNovo, mulherVelha, mulherNova, soma, produto;

        System.out.println("Digite a idade do primeiro homem: ");
        homem01 = entradaDeDados.nextInt();

        System.out.println("Digite a idade do segundo homem: ");
        homem02 = entradaDeDados.nextInt();

        System.out.println("Digite a idade da primeira mulher: ");
        mulher01 = entradaDeDados.nextInt();

        System.out.println("Digite a idade da segunda mulher: ");
        mulher2 = entradaDeDados.nextInt();

        if (homem01 > homem02) {
            homemVelho = homem01;
            homemNovo = homem02;
        } else {
            homemVelho = homem02;
            homemNovo = homem01;
        }

        if (mulher01 > mulher2) {
            mulherVelha = mulher01;
            mulherNova = mulher2;
        } else {
            mulherVelha = mulher2;
            mulherNova = mulher01;
        }

        soma = homemVelho + mulherNova;
        produto = homemNovo * mulherVelha;

        System.out.println("Soma (homem mais velho + mulher mais nova): " + soma);
        System.out.println("Produto (homem mais novo * mulher mais velha): " + produto);

        entradaDeDados.close();
    }
}
