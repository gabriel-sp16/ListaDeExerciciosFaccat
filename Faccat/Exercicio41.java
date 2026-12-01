package Faccat;

import java.util.Scanner;

public class Exercicio41 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        float n1, n2, n3, mediaExercicios, mediaAproveitamento;
        String conceito;

        System.out.println("Digite a nota 1: ");
        n1 = entradaDeDados.nextFloat();

        System.out.println("Digite a nota 2: ");
        n2 = entradaDeDados.nextFloat();

        System.out.println("Digite a nota 3: ");
        n3 = entradaDeDados.nextFloat();

        System.out.println("Digite a media dos exercicios: ");
        mediaExercicios = entradaDeDados.nextFloat();

        mediaAproveitamento = (n1 + (n2 * 2) + (n3 * 3) + mediaExercicios) / 7f;

        if (mediaAproveitamento >= 9.0f) {
            conceito = "A";
        } else if (mediaAproveitamento >= 7.5f) {
            conceito = "B";
        } else if (mediaAproveitamento >= 6.0f) {
            conceito = "C";
        } else {
            conceito = "D";
        }

        System.out.println("Media de Aproveitamento: " + mediaAproveitamento);
        System.out.println("Conceito: " + conceito);

        entradaDeDados.close();
    }
}
