

package Faccat;

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        float salarioFixo, comissaoPorCarro, totalVendas, salarioFinal;
        int carrosVendidos;

        System.out.println("Digite o valor do salario fixo do funcionario: ");
        salarioFixo = entradaDeDados.nextFloat();

        System.out.println("Digite a comissao fixa para cada carro vendido: ");
        comissaoPorCarro = entradaDeDados.nextFloat();

        System.out.println("Digite quantos carros o funcionario vendeu: ");
        carrosVendidos = entradaDeDados.nextInt();

        System.out.println("Digite o valor total das vendas efetuadas: ");
        totalVendas = entradaDeDados.nextFloat();

        salarioFinal = salarioFixo + (carrosVendidos * comissaoPorCarro) + (totalVendas * 0.05f);

        System.out.println("O salario final do vendedor e: " + salarioFinal);

        entradaDeDados.close();
    }
}

