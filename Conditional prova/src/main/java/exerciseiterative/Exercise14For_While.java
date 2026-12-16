package exerciseiterative;

import java.util.Scanner;

public class Exercise14For_While {
     static void main() {
        Scanner teclat = new Scanner(System.in);
        float nota = 0;
        int counter = 0;
        float sum = 0;
        float promig = 0;
        for (int count = 0;count < 7; count++){
            System.out.print("Introdueix nota: ");
            nota = teclat.nextFloat();
            while (nota < 0 || nota > 10){
                System.out.println("Incorrecta");
                System.out.print("Introdueix nota: ");
                nota = teclat.nextFloat();
            }
            sum += nota;
            counter += 1;
        }
        System.out.println("Totes les notes sumen " + sum);
        System.out.println(counter);
        promig = sum / counter;
        System.out.println("La mitjana de les notes es: " + promig);
     }
}
