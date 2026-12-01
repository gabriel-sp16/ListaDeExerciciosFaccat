package Faccat;

import java.util.Scanner;

public class Exercicio43 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        float a, b, c;
        String mens;

        System.out.println("Digite o valor do lado A: ");
        a = entradaDeDados.nextFloat();

        System.out.println("Digite o valor do lado B: ");
        b = entradaDeDados.nextFloat();

        System.out.println("Digite o valor do lado C: ");
        c = entradaDeDados.nextFloat();

        if (a < (b + c) && b < (a + c) && c < (a + b)) {
            if (a == b && b == c) {
                mens = "Triangulo Equilatero";
            } else if (a == b || b == c || a == c) {
                mens = "Triangulo Isosceles";
            } else {
                mens = "Triangulo Escaleno";
            }
        } else {
            mens = "Nao e possivel formar um triangulo";
        }

        System.out.println(mens);

        entradaDeDados.close();
    }
}