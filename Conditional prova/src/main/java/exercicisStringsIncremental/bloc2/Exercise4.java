package exercicisStringsIncremental.bloc2;

import java.util.Scanner;

public class Exercise4 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        String word, sentence;
        int position1, position2, counter = 0;
        System.out.print("Introdueix frase: ");
        sentence = keyboard.nextLine();
        System.out.print("introdueix una paraula: ");
        word = keyboard.nextLine();
        position1 = sentence.indexOf(word);
        if (sentence.contains(word)==true) {
            if (position1 != -1) {
                System.out.println("La paraula esta a la posició: " + position1);
            }
            position2 = sentence.lastIndexOf(word);
            if (position2 != -1) {
                System.out.println("La paraula apareix a la cadena per última vegada  a: " + position2);
            }
            int position = sentence.indexOf(word);

            while (sentence.contains(word) == true) {
                counter++;
                sentence = sentence.substring(position + word.length());
                position = sentence.indexOf(word);
            }
        }
        else{
            System.out.println("La paraula no apareix a la frase");
        }
    }
}
