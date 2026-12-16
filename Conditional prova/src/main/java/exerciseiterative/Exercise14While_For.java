package exerciseiterative;

import java.util.Scanner;

public class Exercise14While_For {
     static void main() {
        Scanner teclat = new Scanner(System.in);
        float nota = 0;
        int counter = 0;
        float sum = 0;
        float promig = 0;
        int count = 0;
        while (count < 5){
            nota = teclat.nextFloat();
            while (nota < 0 || nota > 10){
                System.out.println("Incorrecta");
                nota = teclat.nextFloat();
            }
            sum += nota;
            counter += 1;
            count++;
        }
        System.out.println(sum);
        promig = sum / counter;
        System.out.println("La mitjana de les notes es: " + promig);
     }
}
