package exercicisStringsIncremental.bloc1;

import java.util.Locale;
import java.util.Scanner;

public class Exercise2 {
    static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String frase;
        System.out.println("Introdueix frase");

        frase = keyboard.nextLine();
        if (frase.isEmpty()){
            System.out.println("Frase buida");
        }
        else {
            System.out.println("La frase amb majuscules és " + frase.toUpperCase());
            System.out.println("La frase amb minuscules és " + frase.toLowerCase());
            System.out.println("La frase original és " + frase);
        }



    }
}
