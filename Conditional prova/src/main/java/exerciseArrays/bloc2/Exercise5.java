package exerciseArrays.bloc2;

import java.util.Scanner;

public class Exercise5 {
    static void main(String[] args) {
        String [] productes = new String[8];
        boolean [] disponibilitat = new boolean[8];
        Scanner keyboard = new Scanner(System.in);
        for  (int i = 0; i < productes.length; i++) {
            System.out.println("Introdueix producte " + (i + 1) + ": ");
            productes[i] = keyboard.nextLine();

            System.out.println("Introdueix disponibilitat " + (i + 1) + ": ");
            disponibilitat[i] = keyboard.nextBoolean();

        }
        for  (int i = 0; i < productes.length; i++) {
            System.out.println("Productes Disponibles: ");
            System.out.println("El producte " + (i + 1) + ": " + disponibilitat[i]);

        }


    }
}
