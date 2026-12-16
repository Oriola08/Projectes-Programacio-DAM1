package exercicisStringsIncremental.bloc3;

import java.util.Scanner;

public class Exercise3 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        String frase, invers1 = "";
        frase = keyboard.nextLine().trim();
        String [] invers = frase.split(" ");
        for (int i = invers.length-1;i>=0;i--){
            invers1 += invers[i];
            if (i!=0) {
                invers1 += " ";
            }
        }
        System.out.println(invers1);


    }
}
