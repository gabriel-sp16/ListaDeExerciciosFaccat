package Faccat;

import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        float horasTrabalhadasMes, salarioHora, salarioTotal, valorHoraExtra, horasExtra;

        System.out.println("Digite quantas horas foram trabalhadas esse mes: ");
        horasTrabalhadasMes = entradaDeDados.nextFloat();

        System.out.println("Digite quanto voce ganha por hora: ");
        salarioHora = entradaDeDados.nextFloat();

        if (horasTrabalhadasMes <= 160) {
            salarioTotal = horasTrabalhadasMes * salarioHora;
            System.out.println("O seu salario sem horas extras e: " + salarioTotal);
        } else {
            horasExtra = horasTrabalhadasMes - 160;
            valorHoraExtra = salarioHora * 1.5f;
            salarioTotal = (160 * salarioHora) + (horasExtra * valorHoraExtra);
            System.out.println("O seu salario com horas extras e: " + salarioTotal);
        }

        entradaDeDados.close();
    }
}
