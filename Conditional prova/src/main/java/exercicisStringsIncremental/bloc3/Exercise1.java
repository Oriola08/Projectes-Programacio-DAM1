package exercicisStringsIncremental.bloc3;

import java.util.Scanner;

public class Exercise1 {
    static void main() {
        Scanner teclat = new Scanner(System.in);
        System.out.print("Introdueix una frase amb espais innecessaris: ");
        String frase = teclat.nextLine();
        String fraseNeta = frase.trim().replaceAll("\\s+", " ");
        System.out.println("Sortida:" + fraseNeta);
    }
}
