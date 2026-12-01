package Faccat;

import java.util.Scanner;

public class Exercicio06 {
    //        Calculo da araea de um triangulo
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        byte valorAltura, valorBase, areaDoTriangulo;
        System.out.println("Digite o valor da base do triangulo: ");
        valorBase = entrada.nextByte();
        System.out.println("Digite o valor da altura do triangulo: ");
        valorAltura = entrada.nextByte();
        areaDoTriangulo = (byte) (valorAltura * valorAltura);
        System.out.println("O valor do seu triangulo é: " + areaDoTriangulo);


    }
}
