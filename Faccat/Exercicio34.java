package Faccat;

import java.util.Scanner;

public class Exercicio34 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int x, y, z;
        String resposta;

        System.out.println("Digite o valor de X: ");
        x = entradaDeDados.nextInt();

        System.out.println("Digite o valor de Y: ");
        y = entradaDeDados.nextInt();

        z = (x * y) + 5;

        if (z <= 0) {
            resposta = "A";
        } else if (z <= 100) {
            resposta = "B";
        } else {
            resposta = "C";
        }

        System.out.println("Valor de Z: " + z);
        System.out.println("Resposta: " + resposta);

        entradaDeDados.close();
    }
}
