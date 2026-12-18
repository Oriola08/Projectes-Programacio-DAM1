package teoriaMatrius.exercicis.bloc2;

import java.util.Scanner;

public class Exercise2 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        int nrows;
        int ncols;
        int filamax = 0, colmax = 0;
        int filamin = 0, colin = 0;

        int[][] nums;

        System.out.println("Escriu les dimencions de la teva matriu: ");
        System.out.println("Files: ");
        nrows = keyboard.nextInt();
        System.out.println("Columnes: ");
        ncols = keyboard.nextInt();
        nums = new int[nrows][ncols];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                System.out.println("Introdueix el valor de [" + i + "][" + j + "]: ");
                nums[i][j] = keyboard.nextInt();
            }
        }
        int maxim = nums[0][0];
        int minim = nums[0][0];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                if (nums[i][j] > maxim) {
                    maxim = nums[i][j];
                    filamax = i;
                    colmax = j;

                }
                if (nums[i][j] < minim) {
                    minim = nums[i][j];
                    filamin = i;
                    colin = j;
                }
            }
        }

        System.out.println("El màxim és: " + maxim + " a la posició: [" + filamax + "][" + colmax + "]");
        System.out.println("El mínim és: " + minim + " a la posició: [" + filamin + "][" + colin + "]");
    }
}
