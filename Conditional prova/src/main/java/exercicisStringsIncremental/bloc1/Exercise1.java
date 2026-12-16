package exercicisStringsIncremental.bloc1;

import java.util.Scanner;

public class Exercise1 {
    static void main(String[] args) {
        String str;
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Escriu Frase: ");
        str = keyboard.nextLine();
        System.out.println("la longitud de ka frase és " + str.length());
        char first = str.charAt(0);
        System.out.println("El primer caracter és " + first);
        int position = str.length()-1 ;
        char last = str.charAt(position);
        System.out.println("El primer caracter és " + last);
        int lenght = str.length()/2;





    }
}
