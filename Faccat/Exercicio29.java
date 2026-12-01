package Faccat;

import java.util.Scanner;

public class Exercicio29 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        float valor1, valor2, valor3, somaDosMaiores;

        System.out.println("Digite o primeiro valor: ");
        valor1 = entradaDeDados.nextFloat();

        System.out.println("Digite o segundo valor: ");
        valor2 = entradaDeDados.nextFloat();

        System.out.println("Digite o terceiro valor: ");
        valor3 = entradaDeDados.nextFloat();

        if (valor1 < valor2 && valor1 < valor3) {
            somaDosMaiores = valor2 + valor3;
        } else if (valor2 < valor1 && valor2 < valor3) {
            somaDosMaiores = valor1 + valor3;
        } else {
            somaDosMaiores = valor1 + valor2;
        }

        System.out.println("A soma dos dois maiores valores e: " + somaDosMaiores);

        entradaDeDados.close();
    }
}
