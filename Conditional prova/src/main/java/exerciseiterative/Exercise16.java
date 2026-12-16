package exerciseiterative;

import java.util.Scanner;

public class Exercise16 {
    static void main() {
        int num = 1;
        int counterNombres = 0;
        int sumaNombres = 0;
        int mitjanaNombres = 0;
        Scanner teclat = new Scanner(System.in);

        while (num != 0){
            if (num > 0 && num<= 10) {
                System.out.print("introdueix nombres: ");
                num = teclat.nextInt();
                counterNombres += 1;
                sumaNombres += num;

            } else {
                System.out.println("Nota incorrecta");
                System.out.print("introdueix nombres: ");
                num = teclat.nextInt();
            }
        }
        mitjanaNombres = sumaNombres/counterNombres;
        System.out.println("La mitjana es" + mitjanaNombres);
    }
}
