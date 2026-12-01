package Faccat;

import java.util.Scanner;

public class Exercicio28 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int valor01, valor02, valor03;
        System.out.println("Digite o primeiro valor inteiro(EX:-1,-2,-3 ou 1,2,3): ");
        valor01 = entradaDeDados.nextInt();
        System.out.println("Digite o segundo valor inteiro(EX:-1,-2,-3 ou 1,2,3): ");
        valor02 = entradaDeDados.nextInt();
        System.out.println("Digite o terceiro valor inteiro(EX:-1,-2,-3 ou 1,2,3): ");
        valor03 = entradaDeDados.nextInt();
        if (valor01 > valor02 && valor01 > valor03) {
            System.out.println("O maior valor é: " + valor01);
        } else if (valor02 > valor01 && valor02 > valor03) {
            System.out.println("O maior valor é: " + valor02);
        } else {
            System.out.println("O maior valor é: " + valor03);
        }
        entradaDeDados.close();
    }
}
