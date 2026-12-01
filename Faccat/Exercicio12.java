package Faccat;

import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int F, C;
        System.out.println("Digite o valor em  Fahrenheit para ele ser tranformado em Celsius: ");
        F = entradaDeDados.nextInt();
        C = ((F - 32) * 5) / 9;
        System.out.println("A temperatura convertida para graus Celsius é :" + C);
        entradaDeDados.close();

    }
}
