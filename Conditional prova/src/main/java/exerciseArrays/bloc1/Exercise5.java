package exerciseArrays.bloc1;

import java.util.Scanner;

public class Exercise5 {
    static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int num[] = new int[8];

        for (int i = 0;i < num.length; i++){
            System.out.println("Introdueix un numero: ");
            num[i] = keyboard.nextInt();
        }
        System.out.print("[");
        for (int i = num.length-1;i >= 0; i--) {
            System.out.print(num[i] + " ");
        }
        System.out.print("]");

    }
}
