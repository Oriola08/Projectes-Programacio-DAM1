package teoriaMatrius.exercicis.bloc2;

import java.util.Scanner;

public class Exercise2 {
    static void main() {
        Scanner keyboard =  new Scanner(System.in);
        int nrows;
        int ncols;
        int minim;
        int maxim;
        int [][] nums;

        System.out.println("Escriu les dimencions de la teva matriu: ");
        System.out.println("Files: ");
        nrows = keyboard.nextInt();
        System.out.println("Columnes: ");
        ncols = keyboard.nextInt();
        nums = new int[nrows][ncols];

        for (int i = 0; i< nums.length;i++) {
            for (int j = 0; j < nums[i].length;j++){
                System.out.printf("[%2d] [%2d]","Introdueix el valor: " + nums[i][j]);
            }
        }

    }
}
