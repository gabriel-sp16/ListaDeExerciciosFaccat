package Faccat;

import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        double salarioAtual, persentualReajuste, valorAumento, novoSalario;
        System.out.println("Digite o seu salario: ");
        salarioAtual = entradaDeDados.nextDouble();
        System.out.println("Digite o persentual de reajuste: ");
        persentualReajuste = entradaDeDados.nextDouble();

        valorAumento = salarioAtual * (persentualReajuste / 100);
        novoSalario = salarioAtual + valorAumento;

        System.out.println("O valor do novo salario é: R$ " + novoSalario);


    }
}
