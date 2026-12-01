package Faccat;

import java.util.Scanner;

public class Exercicio32 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        String time1, time2;
        int gols1, gols2;

        System.out.println("Digite o nome do primeiro time: ");
        time1 = entradaDeDados.nextLine();

        System.out.println("Digite o numero de gols do " + time1 + ": ");
        gols1 = entradaDeDados.nextInt();
        entradaDeDados.nextLine(); // Limpa o buffer do teclado

        System.out.println("Digite o nome do segundo time: ");
        time2 = entradaDeDados.nextLine();

        System.out.println("Digite o numero de gols do " + time2 + ": ");
        gols2 = entradaDeDados.nextInt();

        if (gols1 > gols2) {
            System.out.println("Vencedor: " + time1);
        } else if (gols2 > gols1) {
            System.out.println("Vencedor: " + time2);
        } else {
            System.out.println("EMPATE");
        }

        entradaDeDados.close();
    }
}
