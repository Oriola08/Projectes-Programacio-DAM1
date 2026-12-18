package teoriaMatrius.exercicis.bloc1;

public class Exercise4 {
    static void main() {
        final int NROWS = 10;
        final int NCOLS = 10;
        int[][] nums = new int[NROWS][NCOLS];
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                nums[i][j] = (i + 1) * (j + 1);
            }
        }
        for (int i = 0; i < NCOLS; i++) {
            System.out.print("  c" + i);
        }
        System.out.println();
        for (int i = 0; i < nums.length; i++) {
            System.out.printf("f%d ", i);
            for (int j = 0; j < nums[i].length; j++) {
                System.out.printf("%03d", nums[i][j]);
                if (j < nums[i].length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

    }
}
