package exerciseiterative;

import java.util.Scanner;

public class Exercise15 {
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        int num;
        int gran = 0;
        int petit = 0;

        for (int i = 1; i <= 8; i++) {
            System.out.print("Introdueix un nombre enter: ");
            num = teclat.nextInt();

            if (i == 1) {
                gran = num;
                petit = num;
            }
            else {
                if (num > gran) {
                    gran = num;
                }

                if (num < petit) {
                    petit = num;
                }
            }
        }

        System.out.println("Nombre més gran: " + gran);
        System.out.println("Nombre més petit: " + petit);

        teclat.close();
    }
}
