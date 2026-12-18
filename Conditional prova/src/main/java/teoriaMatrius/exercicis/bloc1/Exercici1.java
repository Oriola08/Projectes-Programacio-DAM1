package teoriaMatrius.exercicis.bloc1;

public class Exercici1 {
    static void main() {
        final int NROWS = 3;
        final int NCOLS = 3;
        int counter = 1;
        int[][] nums = new int[NROWS][NCOLS];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                nums[i][j] = counter++;
            }
        }

        for (int i = 0; i < nums.length; i++) {
            System.out.print("[");
            for (int j = 0; j < nums[i].length; j++) {
                System.out.print(nums[i][j]);
            }
            System.out.println("]");
        }
    }
}
