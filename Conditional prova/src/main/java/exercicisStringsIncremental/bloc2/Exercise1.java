package exercicisStringsIncremental.bloc2;

import java.util.Scanner;

public class Exercise1 {
    static void main() {

        Scanner keyboard = new Scanner(System.in);
        String frase,nom, cognom1, cognom2;

        frase = keyboard.nextLine();
        int primer_espai = frase.indexOf(" ");
        int ultim_espai = frase.lastIndexOf(" ");

        nom = frase.substring(0,primer_espai);

        if (primer_espai != ultim_espai) {
            cognom1 = frase.substring(primer_espai+1,ultim_espai);
            cognom2 = frase.substring(ultim_espai+1);
            System.out.println("Nom: " + nom);
            System.out.println("Cognom: " + cognom1);
            System.out.println("Segon Cognom: " + cognom2);
        }
        else {
            cognom1 = frase.substring(primer_espai+1);
            System.out.println("Nom: " + nom);
            System.out.println("Cognom: " + cognom1);
        }
    }
}
