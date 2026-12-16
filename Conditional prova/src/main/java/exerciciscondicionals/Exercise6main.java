package exercicis;

import java.util.Scanner;

public class Exercise6main {
    static void main () {
        int nota;
        System.out.println("Introduiu La nota a avaluar: ");
        Scanner keyboard = new Scanner(System.in);
        nota = keyboard.nextInt();
        if (nota < 0 || nota > 10) {
            System.out.println("Nota incorrecta");
        }
        else if (nota <4) {
            System.out.println("Suspés");
        }
        else if (nota <= 6){
            System.out.println("Aprovat");
        }
        else if (nota <= 7) {
            System.out.println("Notable");
        }
        else if (nota < 10) {
            System.out.println("Exelent");
        }
        else {
            System.out.println("Matricula d'honor");
        }
    }
}
