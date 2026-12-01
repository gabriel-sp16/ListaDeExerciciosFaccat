package Faccat;

import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int valor1;
        System.out.println("Digite um valor inteiro(EX:1,2,3 ou -1,-2,-3): ");
        valor1 = entradaDeDados.nextInt();
        if (valor1 >= 0) {
            System.out.println("O valor digitado é positivo");
        } else {
            System.out.println("O valor digitado é negativo");
        }
        entradaDeDados.close();
    }
}
