package Faccat;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner entradaDedados = new Scanner(System.in);
        double custoDeFabrica, percentualDistribuidor, percentualImpostos, custoFinal;
        System.out.printf("Digite o custo de fabrica do carro: ");
        custoDeFabrica = entradaDedados.nextDouble();

        percentualDistribuidor = custoDeFabrica * 0.28;
        percentualImpostos = custoDeFabrica * 0.45;

        custoFinal = custoDeFabrica + percentualDistribuidor + percentualImpostos;

        System.out.println("O custo final ao consumidor é: " + custoFinal);


    }
}
