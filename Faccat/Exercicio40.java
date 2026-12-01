package Faccat;

import java.util.Scanner;

public class Exercicio40 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        String nomeProduto;
        int quantidade;
        float precoUnitario, total, desconto, totalPagar;

        System.out.println("Digite o nome do produto: ");
        nomeProduto = entradaDeDados.nextLine();

        System.out.println("Digite a quantidade adquirida: ");
        quantidade = entradaDeDados.nextInt();

        System.out.println("Digite o preco unitario: ");
        precoUnitario = entradaDeDados.nextFloat();

        total = quantidade * precoUnitario;

        if (quantidade <= 5) {
            desconto = total * 0.02f;
        } else if (quantidade <= 10) {
            desconto = total * 0.03f;
        } else {
            desconto = total * 0.05f;
        }

        totalPagar = total - desconto;

        System.out.println("Produto: " + nomeProduto);
        System.out.println("Total: R$ " + total);
        System.out.println("Desconto: R$ " + desconto);
        System.out.println("Total a pagar: R$ " + totalPagar);

        entradaDeDados.close();
    }
}
