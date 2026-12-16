package exerciseiterative;

import java.util.Scanner;

public class exercise13For {
    static void main() {
        int num;
        int sum = 0;
        Scanner teclat = new Scanner(System.in);
        System.out.println("introdueix numero: ");
        num = teclat.nextInt();

        for (int counter = 1;counter <= 10;counter++) {
            if (num >= 0) {
                sum++;
            }
            System.out.println("introdueix numero: ");
            num = teclat.nextInt();
        }
        System.out.println("La quantitat de nombres positius es: " + sum);
    }
}
