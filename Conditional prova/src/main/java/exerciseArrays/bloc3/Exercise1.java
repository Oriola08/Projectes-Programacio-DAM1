package exerciseArrays.bloc3;

import java.util.Scanner;

public class Exercise1 {
    static void main() {
        final int SIZE = 10;
        Scanner keyboard = new Scanner(System.in);
        int [] num = new int[SIZE];
        int suma = 0;
        float mitjana;

        for(int i = 0;i< SIZE;i++) {
            System.out.println("Introdueix un numero");
            num [i] = keyboard.nextInt();
            suma +=  num [i];
        }
        mitjana = ((float) suma) / SIZE;
        keyboard.close();
        System.out.println("La mitjana dels nombres introduit es: " + mitjana);
        System.out.println("La suma dels nombres introduits es: " + suma);

    }
}
