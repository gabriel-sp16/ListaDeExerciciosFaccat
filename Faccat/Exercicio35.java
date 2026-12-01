package Faccat;

import java.util.Scanner;

public class Exercicio35 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        float litros, total = 0;
        String tipo;

        System.out.println("Digite a quantidade de litros vendidos: ");
        litros = entradaDeDados.nextFloat();
        entradaDeDados.nextLine(); // Limpa o buffer

        System.out.println("Digite o tipo de combustivel ('A' para Alcool ou 'G' para Gasolina): ");
        tipo = entradaDeDados.nextLine();

        if (tipo.equalsIgnoreCase("A")) {
            if (litros <= 20) {
                total = litros * (2.90f * 0.97f);
            } else {
                total = litros * (2.90f * 0.95f);
            }
        } else if (tipo.equalsIgnoreCase("G")) {
            if (litros <= 20) {
                total = litros * (3.30f * 0.96f);
            } else {
                total = litros * (3.30f * 0.94f);
            }
        } else {
            System.out.println("Tipo de combustivel invalido!");
        }

        System.out.println("Valor a ser pago: R$ " + total);

        entradaDeDados.close();
    }
}