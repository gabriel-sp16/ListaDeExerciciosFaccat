package Faccat;

import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        byte horaInicio, horaFinal, tempoTotalDaPartida;

        System.out.println("Digite a hora de inicio da partida de xadrez: ");
        horaInicio = entradaDeDados.nextByte();

        System.out.println("Digite a hora que se finalizou a partida de xadrez: ");
        horaFinal = entradaDeDados.nextByte();

        if (horaInicio < horaFinal) {
            tempoTotalDaPartida = (byte) (horaFinal - horaInicio);
        } else {
            tempoTotalDaPartida = (byte) ((24 - horaInicio) + horaFinal);
        }

        System.out.println("O tempo total da partida foi: " + tempoTotalDaPartida + " hora(s).");

        entradaDeDados.close();
    }
}