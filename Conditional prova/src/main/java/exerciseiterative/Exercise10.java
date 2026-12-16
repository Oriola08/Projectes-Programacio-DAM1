package exerciseiterative;

import java.util.Scanner;

public class Exercise10 {
    static void main() {
        final int secret = 70;
        int num;
        boolean found = false;
        Scanner keyboard = new Scanner(System.in);

        while (!found) {
            System.out.print("Esbrina quin es el numero secret");
            num = keyboard.nextInt();
            ;
            if (num < secret) {
                System.out.println("El numero que busques és més petit");
            }
            if (num > secret) {
                System.out.println("El numero que busques és més gran");
            } else {
                System.out.println("Has guanyat");
                found = true;
            }
        }
    }
}
