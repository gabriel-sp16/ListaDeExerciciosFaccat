package Faccat;

import java.util.Scanner;

public class Exercicio27 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int valor;
        System.out.println("Digite um valor inteiro(EX:-1,-2,-3 ou 1,2,3): ");
        valor = entradaDeDados.nextInt();
        if (valor > 0) {
            System.out.println("O valor inteiro é positivo");
        } else if (valor == 0) {
            System.out.println("O valor é 0");

        } else {
            System.out.println("O valor é negativo");
        }
        entradaDeDados.close();
    }
}
