package Faccat;

import java.util.Scanner;

public class Exercicio37 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        float kgMorango, kgMaca, valorMorango, valorMaca, kgTotal, valorBruto, valorFinal;

        System.out.println("Digite a quantidade (em Kg) de morangos: ");
        kgMorango = entradaDeDados.nextFloat();

        System.out.println("Digite a quantidade (em Kg) de macas: ");
        kgMaca = entradaDeDados.nextFloat();

        if (kgMorango <= 5) {
            valorMorango = kgMorango * 2.50f;
        } else {
            valorMorango = kgMorango * 1.80f;
        }

        if (kgMaca <= 5) {
            valorMaca = kgMaca * 2.20f;
        } else {
            valorMaca = kgMaca * 1.50f;
        }

        kgTotal = kgMorango + kgMaca;
        valorBruto = valorMorango + valorMaca;

        if (kgTotal > 8 || valorBruto > 25) {
            valorFinal = valorBruto * 0.90f;
        } else {
            valorFinal = valorBruto;
        }

        System.out.println("Valor a ser pago pelo cliente: R$ " + valorFinal);

        entradaDeDados.close();
    }
}
