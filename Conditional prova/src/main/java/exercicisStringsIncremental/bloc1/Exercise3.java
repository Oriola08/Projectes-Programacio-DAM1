package exercicisStringsIncremental.bloc1;

import java.util.Locale;
import java.util.Scanner;

public class Exercise3 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        String contr1;
        String contr2;

        System.out.println("Introdueix contrassenya: ");
        contr1 = keyboard.nextLine();
        System.out.println("Confirma-la");
        contr2 = keyboard.nextLine();

        if (contr1.equals(contr2)) {
            System.out.println("Les contrassenyes coincideixen exactament");
        } else {
            contr1 = contr1.toLowerCase();
            contr2 = contr2.toLowerCase();

            if (contr1.compareTo(contr2) == 0){
                System.out.println("Les contrasenyes coincideixen, sense tenir en compte minuscules o majuscules");
            } else {
                System.out.println("Les contrasenyes no coincideixen");
            }
        }
    }
}
