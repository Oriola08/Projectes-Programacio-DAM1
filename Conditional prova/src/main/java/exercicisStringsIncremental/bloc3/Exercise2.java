package exercicisStringsIncremental.bloc3;

import java.util.Scanner;

public class Exercise2 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        String frase, substituir, paraula_nova,frase_nova;

        System.out.println("Escriu la frase que vulguis: ");
        frase = keyboard.nextLine();
        System.out.println("Escri la paraula que vols substituir: ");
        substituir = keyboard.next();
        System.out.println("Escriu la paraula nova: ");
        paraula_nova = keyboard.next();

        frase_nova = frase.replace(substituir,paraula_nova);

        System.out.println("La frase s'ha pogut substituir: " + frase_nova);





    }
}
