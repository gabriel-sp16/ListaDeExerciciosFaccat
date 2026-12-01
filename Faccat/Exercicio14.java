package Faccat;

import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int valor1;
        System.out.println("Digite um valor de um numero inteiro(EX:1,2,3): ");
        valor1 = entradaDeDados.nextInt();
        if (valor1 > 10) {
            System.out.println("O numero digitado é maior que 10 ");

        } else {
            System.out.println("O numero digitado não é menor que 10 ");
        }
        entradaDeDados.close();

    }
}
