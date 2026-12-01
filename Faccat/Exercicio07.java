package Faccat;

import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
//        Algoritimo que ira ler a idade da pessoa em dias
        Scanner entradaDeDados = new Scanner(System.in);
        int anos, meses, dias;
        System.out.println("Escreva quantos anos voce tem: ");
        anos = entradaDeDados.nextInt();
        meses = anos * 12;
        dias = meses * 30;
        System.out.println("voce tem " + anos + " anos," + meses + " meses," + dias + " dias de vida");
//    tem que ser revisado
    }
}
