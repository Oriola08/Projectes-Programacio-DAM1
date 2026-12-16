package exerciseiterative.IterativeExercices2;

import java.util.Scanner;

public class Exercise2 {
    static void main(String[] args) {
        int num;
        int parell = 0;
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Digues un numero de parells: ");
        num = keyboard.nextInt();
        for (int i = 0;i<num;i++){
            System.out.println(parell);
            parell = parell + 2;
        }
        keyboard.close();
    }
}
