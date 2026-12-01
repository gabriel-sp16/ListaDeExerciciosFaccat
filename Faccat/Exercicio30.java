package Faccat;

import java.util.Scanner;

public class Exercicio30 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        float valor1, valor2, valor3;

        System.out.println("Digite o primeiro valor: ");
        valor1 = entradaDeDados.nextFloat();

        System.out.println("Digite o segundo valor: ");
        valor2 = entradaDeDados.nextFloat();

        System.out.println("Digite o terceiro valor: ");
        valor3 = entradaDeDados.nextFloat();

        if (valor1 < valor2 && valor2 < valor3) {
            System.out.println("Ordem crescente: " + valor1 + ", " + valor2 + ", " + valor3);
        } else if (valor1 < valor3 && valor3 < valor2) {
            System.out.println("Ordem crescente: " + valor1 + ", " + valor3 + ", " + valor2);
        } else if (valor2 < valor1 && valor1 < valor3) {
            System.out.println("Ordem crescente: " + valor2 + ", " + valor1 + ", " + valor3);
        } else if (valor2 < valor3 && valor3 < valor1) {
            System.out.println("Ordem crescente: " + valor2 + ", " + valor3 + ", " + valor1);
        } else if (valor3 < valor1 && valor1 < valor2) {
            System.out.println("Ordem crescente: " + valor3 + ", " + valor1 + ", " + valor2);
        } else {
            System.out.println("Ordem crescente: " + valor3 + ", " + valor2 + ", " + valor1);
        }

        entradaDeDados.close();
    }
}
