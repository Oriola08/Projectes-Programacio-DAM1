package exerciseiterative.IterativeExercices2;

import java.util.Scanner;

public class Exercise3 {
    static void main(String[] args) {
        int num = 0;
        int sumanombres = 0;
        Scanner keyboard = new Scanner(System.in);

        while (num >= 0){
            System.out.println("Introdueix nombre a sumar: ");
            num = keyboard.nextInt();
            sumanombres += num;

        }
        System.out.println(sumanombres);
        keyboard.close();
    }
}
