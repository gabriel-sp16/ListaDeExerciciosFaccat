package Faccat;

import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int anoAtual, anoNacimento, idadeAtual;
        System.out.println("Digite o ano de nascimento: ");
        anoNacimento = entradaDeDados.nextInt();
        System.out.println("Digite o ano atual: ");
        anoAtual = entradaDeDados.nextInt();
        idadeAtual = anoAtual - anoNacimento;
        if (idadeAtual >= 18) {
            System.out.println("Obrigatorio votar");
        } else if (idadeAtual >= 16) {
            System.out.println("Pode votar(opicional)");
        } else {
            System.out.println("Não pode votar");
        }
        entradaDeDados.close();
    }
}
