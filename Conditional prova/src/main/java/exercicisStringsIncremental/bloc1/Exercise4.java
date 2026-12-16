package exercicisStringsIncremental.bloc1;

import java.util.Scanner;

public class Exercise4 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("introdueix el teu nom: ");
        String name_surname = keyboard.nextLine().toUpperCase();
        String [] initials = name_surname.split(" ");
        for (int i = 0;i< initials.length;i++){
            System.out.print(initials[i].charAt(0));
            if (i != initials.length -1){
                System.out.print(".");
            }
        }
    }
}
