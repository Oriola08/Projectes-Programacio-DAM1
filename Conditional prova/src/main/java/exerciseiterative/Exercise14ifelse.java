package exerciseiterative;

import java.util.Scanner;

public class Exercise14ifelse {
     static void main() {
        Scanner teclat = new Scanner(System.in);
        double nota = 0;
        int counter = 0;
        double sum = 0;
        double promig = 0;
        int count = 0;
        while (count < 5){
            nota = teclat.nextDouble();
            if (nota>=0||nota<=10) {
                sum += nota;
                counter += 1;
                count++;
            }
            else {
                System.out.println("Incorrecte");
            }
        }
        System.out.println(sum);
        promig = sum / counter;
        System.out.println("La mitjana de les notes es: " + promig);
     }
}
