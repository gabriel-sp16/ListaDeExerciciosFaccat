package Faccat;

import java.util.Scanner;

public class Exercicio24 {
    public static void main(String[] args) {
        Scanner EntradaDeDados = new Scanner(System.in);
        float salarioFixo, valorDeVendas, salarioTotal, comissaoBase, comissaoExcedente;
        System.out.println("Digite o valor do salario fixo do vendedor: ");
        salarioFixo = EntradaDeDados.nextFloat();
        System.out.println("Digite o valor de vendas efetuadas pelo vendedor: ");
        valorDeVendas = EntradaDeDados.nextFloat();
        if (valorDeVendas <= 1500) {
            salarioTotal = salarioFixo + (valorDeVendas * 0.03f);

        } else {
            comissaoBase = (1500 * 0.03f);
            comissaoExcedente = (valorDeVendas - 1500) * 0.05f;
            salarioTotal = salarioFixo + comissaoBase + comissaoExcedente;
        }

        System.out.println("O salario total é: " + salarioTotal);
        EntradaDeDados.close();
    }
}
