package exerciseiterative;

import java.util.Scanner;

public class Exercise7Ifelse {
    static void main() {
        int option = 0;
        Scanner teclat = new Scanner(System.in);

        do {
            System.out.println("Hola");
            System.out.println("Benvingut al programa");
            System.out.println("Sortir");

            option = teclat.nextInt();
            if (option == 1){
                System.out.println("Hola");
            }else if (option == 2){
                System.out.println("Benvingut al programa");
            }else {
                System.out.println("Error");
            }
        }while (option != 3);
        System.out.println("Sortint");
        teclat.close();
    }
}
