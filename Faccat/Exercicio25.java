package Faccat;

import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        int numeroConta;
        float saldo, debito, credito, saldoAtual;

        System.out.println("Digite o numero da conta do cliente: ");
        numeroConta = entradaDeDados.nextInt();

        System.out.println("Digite o saldo da conta: ");
        saldo = entradaDeDados.nextFloat();

        System.out.println("Digite o valor do debito: ");
        debito = entradaDeDados.nextFloat();

        System.out.println("Digite o valor do credito: ");
        credito = entradaDeDados.nextFloat();

        saldoAtual = saldo - debito + credito;

        System.out.println("O saldo atual da conta " + numeroConta + " e: " + saldoAtual);

        if (saldoAtual >= 0) {
            System.out.println("Saldo Positivo");
        } else {
            System.out.println("Saldo Negativo");
        }

        entradaDeDados.close();
    }
}
