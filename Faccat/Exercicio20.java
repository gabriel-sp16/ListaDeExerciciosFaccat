package Faccat;

import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        float valor01, valor02;
        System.out.println("Digite o primeiro valor: ");
        valor01 = entradaDeDados.nextFloat();
        System.out.println("Digite o segundo valor: ");
        valor02 = entradaDeDados.nextFloat();
        if (valor01 < valor02) {
            System.out.println("O valor crescente ficou : " + valor01 + "," + valor02);
        } else if (valor01 <= valor02) {
            System.out.println("Os valores são iguais : " + valor02 + "," + valor01);
        } else {
            System.out.println("O valor cresente ficou : " + valor02 + "," + valor01);
        }
        entradaDeDados.close();
    }
}
