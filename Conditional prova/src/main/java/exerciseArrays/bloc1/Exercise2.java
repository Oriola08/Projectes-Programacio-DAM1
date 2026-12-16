package exerciseArrays.bloc1;

import java.util.Scanner;

public class Exercise2 {
    static void main(String[] args) {
        final int SIZE = 6;
        Scanner keyboard = new Scanner(System.in);
        int ages[] = new int[SIZE];

        for (int i = 0;i <SIZE; i++){
            System.out.println("Introdueix una edat: ");
            ages[i] = keyboard.nextInt();

        }
        System.out.print("[");
        for (int i = 0;i <SIZE; i++) {
            System.out.print(ages[i] + " ");
        }
        System.out.print("]");
        System.out.println(ages);
    }
}
