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
                System.out.printf("Introdueix el valor [%2d][%2d]: ", i, j);
                nums[i][j] = keyboard.nextInt();
            }
        }

        minim = nums[0][0];
        maxim = nums[0][0];
        int filamax = 0,columnamax = 0;
        int filamin = 0,columnaminim = 0;

        for (int i = 0; i < nums.length; i++) {
            for  (int j = 0; j < nums[i].length; j++) {
                if (nums[i][j] < minim){
                    minim = nums[i][j];
                    filamin = i;
                    columnaminim = j;
                }
                if (nums[i][j] > maxim){
                    maxim = nums[i][j];
                    filamax = i;
                    columnamax = j;
                }

            }
        }
        System.out.println("Màxim : " + maxim + " a la posició [" + filamax + "][" + columnamax + "]");
        System.out.println("Mínim : " + minim + " a la posició [" + filamin + "][" + columnaminim + "]");
    }
}
