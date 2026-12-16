package exerciseiterative.IterativeExercices2;

import java.util.Scanner;

public class Exercise4 {
    static void main(String[] args) {
        int num = 0;
        int sumaparells = 0;
        Scanner keyboard = new Scanner(System.in);
        for (int i = 0;i < 10;i++){
            System.out.println("Introdueix un nombre");
            num = keyboard.nextInt();
            if (num % 2 == 0){
                sumaparells += num;
                System.out.println("Parells!");
            }
            else {
                System.out.println("Imparells!");
            }
        }
        System.out.println("La suma de nombres és: " + sumaparells);
    }
}
