package exerciseiterative;

import java.util.Scanner;

public class Exercise17 {
    static void main() {
        int num = 0;
        Scanner teclat = new Scanner(System.in);
        num = teclat.nextInt();
        for (int counter = num;counter < 2; counter-= 1){
            System.out.println(counter);
        }
    }
}
