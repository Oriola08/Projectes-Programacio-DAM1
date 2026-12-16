package exercicisStringsIncremental.bloc2;

import java.util.Scanner;

public class Esercise2 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Entrada: ");
        String nom_sencer;
        nom_sencer = keyboard.nextLine().trim();
        String nom= "", resta = "";
        int pos;
        pos = nom_sencer.lastIndexOf(".");
        if (pos!= -1){
            nom = nom_sencer.substring(0,pos);
            resta = nom_sencer.substring(pos + 1,nom_sencer.length());
            System.out.println("Nom: " + nom);
            System.out.println("Extensió: " + resta);
        }
        if (nom_sencer.contains("jpg") || nom_sencer.contains("png") || nom_sencer.contains("jpeg") || nom_sencer.contains("web")) {
            System.out.println("És una imatge: Si");
        }
        else {
            System.out.println("És una imatge: No");
        }

    }
}
