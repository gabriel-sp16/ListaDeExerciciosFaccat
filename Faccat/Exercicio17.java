package Faccat;

import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner entradaDedados = new Scanner(System.in);
        float notaAvaliacao1, notaAvaliacao2, mediaNotaAvaliacoes;
        System.out.println("Digite o primeiro nota da avaliação do aluno: ");
        notaAvaliacao1 = entradaDedados.nextFloat();
        System.out.println("Digite a segunda nota da avaliação do aluno: ");
        notaAvaliacao2 = entradaDedados.nextFloat();
        mediaNotaAvaliacoes = ((notaAvaliacao1 + notaAvaliacao2) / 2);
        if (mediaNotaAvaliacoes >= 6) {
            System.out.println("O aluno foi aprovado");

        } else {
            System.out.println("O aluno foi reprovado");
        }
        entradaDedados.close();

    }
}
