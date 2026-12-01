package Faccat;

import java.util.Scanner;

public class Exercicio33 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        float valor01, valor02;

        System.out.println("Digite o primeiro valor: ");
        valor01 = entradaDeDados.nextFloat();

        System.out.println("Digite o segundo valor: ");
        valor02 = entradaDeDados.nextFloat();

        if (valor01 == valor02) {
            System.out.println("Numeros iguais");
        } else if (valor01 > valor02) {
            System.out.println("Primeiro e maior");
        } else {
            System.out.println("Segundo maior");
        }

        entradaDeDados.close();
    }
}
