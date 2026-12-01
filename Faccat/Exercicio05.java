package Faccat;

import java.util.Scanner;

public class Exercicio05 {
    private static int antecessor;

    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int antecessor,valor;
        System.out.println("Digite o valor inteiro para ver qual sera seu antecessor:");
        valor = entradaDeDados.nextInt();
        antecessor = valor - 1;
        System.out.println("O seu antecessor é: " + antecessor);
    }
}
