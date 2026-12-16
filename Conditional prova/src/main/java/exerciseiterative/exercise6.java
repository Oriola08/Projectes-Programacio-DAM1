package exerciseiterative;

import java.util.Scanner;

public class exercise6 {
    static void main () {
        int cont = 0;
        while (cont != 1234) {
            System.out.print("Introdueix una contrassenya: ");
            Scanner keyboard = new Scanner(System.in);
            cont = keyboard.nextInt();
        }
        System.out.println("S'ha pogut accedir");
    }
}
