package exerciseiterative;

import java.util.Scanner;

public class Exercise7SwitchCase {
    static void main() {
        int option = 0;
        Scanner teclat = new Scanner(System.in);

        do {
            System.out.println("Hola");
            System.out.println("Benvingut al programa");
            System.out.println("Sortir");

            option = teclat.nextInt();

            switch (option){
                case 1:
                    System.out.println("Hola");
                    break;
                case 2:
                    System.out.println("Benvinguts al programa");
                    break;
                case 3:
                    System.out.println("Sortint");
                    break;
                default:
                    System.out.println("Error");
            }
        }while (option != 3);
        teclat.close();
    }
}
