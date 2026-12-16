package exerciseArrays.bloc2;

import java.util.Scanner;

public class Exercise3 {
    static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Quants alumnes vols per activitat: ");
        int alumnes = keyboard.nextInt();
        String noms[] = new String[alumnes];
        for (int i = 0; i < noms.length; i++) {
            System.out.println("Introdueix el nom");
            noms[i] = keyboard.next();

        }

        for (int i = 0; i < noms.length; i++) {
            System.out.println(noms.length + noms[i] + " ");
        }



    }
}
