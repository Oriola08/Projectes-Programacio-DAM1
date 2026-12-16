package inscaparrella.exam;

import java.util.Scanner;

public class Exercise2Main {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        int num = 1;
        int divisor = 0;
        int sumadivisor = 0;


        do{
            if (num >= 1) {
                System.out.println("Introdueix un numero superior a 1: ");
                num = keyboard.nextInt();
                for (int i = num;num<1;) {
                    divisor = num/ 2;
                    num = divisor;
                    sumadivisor += divisor;
                    System.out.println(divisor);
                }

                if (sumadivisor == num) {
                    System.out.println("El " + num + " es un numero PERFECTE");
                } else if (sumadivisor > num) {
                    System.out.println("El numero " + num + " es un numero Abundant");
                } else {
                    System.out.println("El numero " + num + " es un numero Defectiu");
                }
            }else {
                System.out.println("Error, introdueix un numero superior a 1: ");
            }
        } while (num<1);


    }
}
