package Faccat;

import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        float nota1, nota2, nota3, mediaFinal;
        System.out.println("Digite a primeiro nota do aluno: ");
        nota1 = entradaDeDados.nextInt();
        System.out.println("Digite a segundo nota do aluno: ");
        nota2 = entradaDeDados.nextInt();
        System.out.println("Digite a terceiro nota do aluno: ");
        nota3 = entradaDeDados.nextInt();
        mediaFinal = ((nota1 * 2 + nota2 * 3 + nota3 * 5) / 10);
        System.out.println("A media desse aluno é: " + mediaFinal);


    }
}
