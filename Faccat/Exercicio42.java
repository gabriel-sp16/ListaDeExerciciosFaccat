package Faccat;

import java.util.Scanner;

public class Exercicio42 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int codigoEmpregado, anoNascimento, anoIngresso, idade, tempoTrabalho;
        int anoAtual = 2026;

        System.out.println("Digite o codigo do empregado: ");
        codigoEmpregado = entradaDeDados.nextInt();

        System.out.println("Digite o ano de nascimento do empregado: ");
        anoNascimento = entradaDeDados.nextInt();

        System.out.println("Digite o ano de ingresso na empresa: ");
        anoIngresso = entradaDeDados.nextInt();

        idade = anoAtual - anoNascimento;
        tempoTrabalho = anoAtual - anoIngresso;

        System.out.println("Empregado: " + codigoEmpregado);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Tempo de trabalho: " + tempoTrabalho + " anos");

        if (idade >= 65 || tempoTrabalho >= 30 || (idade >= 60 && tempoTrabalho >= 25)) {
            System.out.println("Requerer aposentadoria");
        } else {
            System.out.println("Nao requerer");
        }

        entradaDeDados.close();
    }
}
