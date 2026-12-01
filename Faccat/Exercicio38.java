package Faccat;

import java.util.Scanner;

public class Exercicio38 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        int codigoUsuario, senha;

        System.out.println("Digite o codigo do usuario: ");
        codigoUsuario = entradaDeDados.nextInt();

        if (codigoUsuario != 1234) {
            System.out.println("Usuario invalido!");
        } else {
            System.out.println("Digite a senha: ");
            senha = entradaDeDados.nextInt();

            if (senha != 9999) {
                System.out.println("Senha incorreta");
            } else {
                System.out.println("Acesso permitido");
            }
        }

        entradaDeDados.close();
    }
}
