package Faccat;

import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner entradaDedados = new Scanner(System.in);
        float quantidade, total01, total02;
        System.out.println("Digite a quantidade de maças compradas: ");
        quantidade = entradaDedados.nextFloat();
        total01 = quantidade * 1.30f;
        total02 = quantidade * 1.00f;
        if (quantidade >= 12) {
            System.out.println("O valor total da compra é: " + total02);

        } else {

            System.out.println("O valor total da compra é: " + total01);
        }
        entradaDedados.close();
    }
}
