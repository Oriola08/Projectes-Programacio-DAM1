package exerciseArrays.bloc3;

import java.util.Scanner;

public class Exercise2 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        int size = 0;
        float mitjana = 0;
        int aprovats = 0;
        int suspesos = 0;
        System.out.println("Quantes notes vols?");
        size = keyboard.nextInt();
        int baixa = 0;
        int alta = 0;
        int nums [] = new int[size];

        for (int i = 0;i < nums.length;i++){
            System.out.println("Introdeixi nota: ");
            nums[i] = keyboard.nextInt();
            mitjana += nums[i];

            if (i == 0){
               alta = nums[0];
               baixa = nums[0];
            }
            if (nums[i] < 5){
                suspesos += 1;
            }
            else {
                aprovats += 1;
            }

            if (nums[i] < baixa) {
                baixa = nums[i];
            }

            if (nums[i] > alta) {
                alta = nums[i];
            }
        }
        mitjana = mitjana/nums.length;
        System.out.println("La mitjana de les notes és: " + mitjana);
        System.out.println("La nota més baixa és: " + baixa);
        System.out.println("La nota més alta és: " + alta);
        System.out.println("La quantitat de aprovats és de: " + aprovats);
        System.out.println("La quantitat de suspesos és de: " + suspesos);

    }
}
