package teoriaMatrius.exercicis.bloc1;

import java.util.Scanner;

public class Exercise2 {
    static void main() {
        int nrows, ncols;
        int[][] nums;
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Indica el numero de files i de columnes de la matriu");
        System.out.println("Files: ");
        nrows = keyboard.nextInt();
        System.out.println("Columnes");
        ncols = keyboard.nextInt();
        nums = new int[nrows][ncols];
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                System.out.printf("Valor[%d][%d]: ", i, j);
                nums[i][j] = keyboard.nextInt();
            }
        }
        System.out.println("La matriu introduida es la següent");
        for (int i = 0; i < nums.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < nums[i].length; j++) {
                System.out.print(nums[i][j] + "\t");
            }
            System.out.println(" ]");
        }

    }
}
