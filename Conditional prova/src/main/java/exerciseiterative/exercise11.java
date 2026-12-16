package exerciseiterative;

import java.util.Scanner;

public class exercise11 {
    static void main () {
        int sum = 0;
        int num;
        int counter = 1;
        Scanner keyboard = new Scanner(System.in);
        num = keyboard.nextInt();
        if (num >= 0) {
            while (counter <= num ){
                sum += 1;
                counter += 1;
                System.out.println(sum);
            }
        } else {
            System.out.println("El nombre no es positiu");
        }
    }
}

