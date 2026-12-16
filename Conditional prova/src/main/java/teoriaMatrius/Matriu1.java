package teoriaMatrius;

import java.util.Random;

public class Matriu1 {
    static void main() {
        final int NROWS = 5;
        final int NCOLS = 5;
        Random rnd = new Random();
        int nums [][] = new int[NROWS][NCOLS];
        for (int i = 0; i< nums.length;i++){
            for (int j = 0;j<nums[i].length;j++){
                nums[i][j] = rnd.nextInt(101);
            }
        }
        for (int i = 0; i< nums.length;i++){
            System.out.print("[");
            for (int j = 0;j<nums[i].length;j++){
                System.out.printf("%02d ",nums[i][j]);
            }
            System.out.printf("]\n");
        }
    }
}
