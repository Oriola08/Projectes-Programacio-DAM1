package exerciseArrays.bloc2;

import java.util.Scanner;

public class Exercise1 {
    static void main(String[] args) {
        String can [] = new String [5];
        Scanner keyboard = new Scanner(System.in);

        for (int i = 0; i < can.length; i++) {
            System.out.println("Introdueix cançó: ");
            can[i] = keyboard.nextLine();
        }
        System.out.print("[");
        for (int i = 0; i < can.length; i++) {
            System.out.print(can[i] + " ");
        }
        System.out.println("]");
    }
}
