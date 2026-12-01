package Faccat;

import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner EntradaDeDados = new Scanner(System.in);
        String nome, sexo;
        float altura, pesoIdeal;
        System.out.println("Digite seu nome('M' para masculino e 'F' para feminino): ");
        nome = EntradaDeDados.nextLine();
        System.out.println("Digite seu sexo: ");
        sexo = EntradaDeDados.nextLine();
        System.out.println("Digite sua altura: ");
        altura = EntradaDeDados.nextFloat();
        if (sexo.equalsIgnoreCase("M")) {
            pesoIdeal = ((float) ((72.7 * altura) - 58));

        } else if (sexo.equals("F")) {
            pesoIdeal = ((float) ((62.1 * altura) - 44.7f));
        } else {
            pesoIdeal = 0;
            System.out.println("Sexo invalido");
        }
        System.out.println("O seu peso ideal é: " + pesoIdeal);
        EntradaDeDados.close();
    }
}
