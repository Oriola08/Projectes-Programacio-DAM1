package exerciseiterative;

import java.util.Scanner;

public class exercise8 {
    static void main() {
        for (int counter = 1; counter <= 10; counter += 1) {
            int num;
            System.out.println("Entra un numero:");
            Scanner keyboard = new Scanner(System.in);
            num = keyboard.nextInt();
            if (num < 0) {
                System.out.println("negatiu");
            } else if (num > 0) {
                System.out.println("positiu");
            } else {
                System.out.println("És 0");
            }
            System.out.println("Volta: " + counter);
        }

    }
}