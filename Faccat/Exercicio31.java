package Faccat;

import java.util.Scanner;

public class Exercicio31 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        float a, b, c;

        System.out.println("Digite o valor do lado A: ");
        a = entradaDeDados.nextFloat();

        System.out.println("Digite o valor do lado B: ");
        b = entradaDeDados.nextFloat();

        System.out.println("Digite o valor do lado C: ");
        c = entradaDeDados.nextFloat();

        if (a < (b + c) && b < (a + c) && c < (a + b)) {
            System.out.println("Formam um triangulo");
        } else {
            System.out.println("Nao formam um triangulo");
        }

        entradaDeDados.close();
    }
}
