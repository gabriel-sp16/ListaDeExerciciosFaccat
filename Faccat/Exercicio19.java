package Faccat;

import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner entradaDados = new Scanner(System.in);
        float valor1, valor2;
        System.out.println("Digite o primeiro valor: ");
        valor1 = entradaDados.nextFloat();
        System.out.println("Digite o segundo valor: ");
        valor2 = entradaDados.nextFloat();
        if (valor1 > valor2) {
            System.out.println("O primeiro valor maior que o segundo " + valor1);

        } else {
            System.out.println("O segundo valor é maior que o primeiro  " + valor2);
        }
        entradaDados.close();
    }

}
