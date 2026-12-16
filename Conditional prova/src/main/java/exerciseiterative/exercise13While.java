package exerciseiterative;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class exercise13While {
    static void main() {
        int num;
        int counter = 1;
        int sum = 0;
        Scanner teclat = new Scanner(System.in);

        while (counter <= 10) {
            System.out.println("introdueix numero: ");
            num = teclat.nextInt();
            if (num >= 0) {
                sum += 1;
            }
            counter += 1;

        }
        System.out.println("La quantitat de nombres positius es de: " + sum);
        teclat.close();
    }
}
