package exercicisStringsIncremental.bloc3;

import java.util.Locale;
import java.util.Scanner;

public class Exercise4 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        int count_a = 0,count_e = 0,count_i = 0,count_o = 0,count_u = 0;

        String text = keyboard.nextLine();
        String ltext = text.toUpperCase();

        for (int i = 0;i<=ltext.length();i++){
            char letter = ltext.charAt(i);
            switch (letter){
                case 'a','à','á','ä' -> count_a++;
                case 'e','è','é','ë' -> count_e++;
                case 'i','ì','í','Ï' -> count_i++;
                case 'o','ò','ó','ö' -> count_o++;
                case 'u','ù','ú','ü' -> count_u++;
            }
        }
        System.out.printf("Entrada: %s a= %d e=%d i=%d o=%d u=%d",count_a,count_e,count_i,count_o,count_u);



    }
}
