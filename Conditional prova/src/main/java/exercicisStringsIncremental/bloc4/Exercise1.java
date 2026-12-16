package exercicisStringsIncremental.bloc4;

import java.util.Scanner;

public class Exercise1 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        String paraula = "";
        boolean palindrom = true;
        int i = 0, j = paraula.length()-1;

        System.out.println("Posa una paraula");
        paraula = keyboard.nextLine().trim();

        while (i<j && palindrom){
            if (paraula.charAt(i)!=paraula.charAt(j)) {
                palindrom = false;
            }
            i++;
            j--;

        }
        if (palindrom == true){
            System.out.println("És un palindrom");
        }
        else {
            System.out.println("No és un palindrom");
        }
    }
}
