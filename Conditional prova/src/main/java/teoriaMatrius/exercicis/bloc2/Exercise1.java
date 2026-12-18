package teoriaMatrius.exercicis.bloc2;

import java.util.Random;

public class Exercise1 {
    static void main() {
        final int NROWS = 5;
        final int NCOLS = 5;
        Random rnd = new Random();
        int nums[][] = new int[NROWS][NCOLS];
        float mitjana = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                nums[i][j] = rnd.nextInt(1, 100);
            }
        }
        for (int i = 0; i < nums.length; i++) {
            System.out.print("[");
            for (int j = 0; j < nums[i].length; j++) {
                System.out.printf("%02d ", nums[i][j]);
            }
            System.out.printf("]\n");
        }
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                mitjana += nums[i][j];
            }
        }
        System.out.println("La suma dels nombres és:" + mitjana);

        mitjana = mitjana / (NCOLS * NROWS);

        System.out.println("La mitjana de tots els numeros de la matriu és: " + mitjana);
    }
}
