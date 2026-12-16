package exercicisStrings;
import com.sun.security.jgss.GSSUtil;

import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

public class StringMain {
    static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int option, aux, indexRequest,indexValue,num,num2;
        String str,word;
        String str2;
        String words [] = null;
        String temp1;
        String temp2;
        char chars[];
        char tmp;

        do {
            System.out.printf("Introdueix una cadena: ");
            str = keyboard.nextLine();
        }while(str.isBlank());

        do {
            System.out.println("-----------------------------------------Menu--------------------------------------------");
            System.out.println("\t 0.  Sortir");
            System.out.println("\t 1.  Canviar cadena de caràcters");
            System.out.println("\t 2.  Longitud de caracters");
            System.out.println("\t 3.  Comptar paraules");
            System.out.println("\t 4.  Buscar una paraula (case-sensitive)");
            System.out.println("\t 5.  Comptar les vegades que apareix una paraula (non case-sensitive)");
            System.out.println("\t 6.  Comparar cadenes (non case-sensitive)");
            System.out.println("\t 7.  Capgirar la cadena de caràcters");
            System.out.println("\t 8.  Mostrar el codi ASCII del caràcter situat a la posició x");
            System.out.println("\t 9.  Mostrar el car`acter situat a la posició x");
            System.out.println("\t 10. Mostrar la posició on apareix, per primer cop, una paraula (case-sensitive)");
            System.out.println("\t 11. Mostrar la posició on apareix, per darrer cop, una paraula (non case-sensitive)");
            System.out.println("\t 12. Substituir una paraula");
            System.out.println("\t 13. Comprovar si la cadena comença per un conjunt de caràcters (case-sensitive)");
            System.out.println("\t 14. Comprovar si la cadena acaba amb un conjunt de caràcters (non case-sensitive)");
            System.out.println("\t 15. Obtenir una subcadena");

            System.out.println("La frase introduida es: " + str);
            System.out.println("Opció: ");
            option = keyboard.nextInt();
            keyboard.nextLine();

            switch (option) {
                case 0:
                    System.out.println("Tancant");
                    break;
                case 1:
                        System.out.printf("Canviar la cadena: ");
                        str = keyboard.nextLine();
                        System.out.println("Has introduit: " + str);
                        break;
                case 2:
                        System.out.println("La cadena de caracters es de " + (words.length));
                        break;
                case 3:
                        words = str.split(" ");
                        System.out.println("La cadena de paraules es de " + (words.length));
                        break;
                case 4:
                    System.out.println("Introdueix la segona cadena de caracters");
                    str2 = keyboard.nextLine();
                    if (str.contains(str2)){
                        System.out.println("La paraula apareix a la cadena");
                    }
                    else {
                        System.out.println("No apareix a la cadena");
                    }
                    break;

                case 5:

                    break;
                case  6:
                    System.out.println("Introdueix la segona cadena");
                    str2 = keyboard.nextLine();
                    if (str.equalsIgnoreCase(str2)){
                        System.out.println("Les cadenes son iguals");
                    }
                    else {
                        System.out.printf("Les cadenes son diferents");
                        temp1= str.toLowerCase();
                        temp2 = str2.toLowerCase();
                        aux = temp1.compareTo(temp2);
                        if (aux < 0) {
                            System.out.println("La cadena alfabèticament és més petita");
                        }
                        else if (aux > 0){
                            System.out.println("La cadena alfabèticament és més gran");
                        }
                    }
                    break;

                case 7:
                    if (!str.isBlank()){
                        System.out.println("Capgirant cadena string");
                        str2 = "";

                        System.out.println(str2);
                        chars = str.toCharArray();
                        aux = chars.length -1;
                        for (int i = 0;i < aux;i++){
                            tmp = chars[aux];
                            chars[aux] = chars[i];
                            chars[i] = tmp;
                            str = new String(chars);
                            aux--;
                        }
                        System.out.println(str);

                    }
                    break;
                case 8:
                    System.out.println("Introdueix la posisció de la cadena (0 -%d): " + (str.length()));
                     indexRequest = keyboard.nextInt() - 1;
                     keyboard.nextLine();
                     if (indexRequest < str.length() && indexRequest >= 0){
                         indexValue = str.codePointAt(indexRequest);
                         System.out.println("El codi asci de la " + str.charAt(indexRequest) + " és " + indexValue);
                     }
                     else {
                         System.out.println("Fora del rang establert");
                     }
                     break;
                case 9:
                    System.out.println("Introdueix la posisció x");
                    indexRequest = keyboard.nextInt() ;
                    keyboard.nextLine();
                    if (indexRequest >= 0 && indexRequest < str.length()){
                        System.out.println("La lletra és " + str.charAt(indexRequest));
                    }
                    else {
                        System.out.println("Fora del rang establert");
                    }
                    break;
                case 10:
                    System.out.println("Introdueix una paraula: ");
                    str2 = keyboard.next();
                    num = str.indexOf(str2);
                    if (num >= 0){
                        System.out.println("La paraula en la posició demanada es la " + num);
                    }
                    else{
                        System.out.println("La paraula no esta a la frase");
                    }
                    break;
                case 11:
                    System.out.println("Posa una paraula");
                    str2 = keyboard.next();
                    num =str.lastIndexOf(str2);
                    if (num >= 0) {
                        System.out.println("L'ultima vegada que apareix la paraula es a la posició: " + num);
                    }
                    else {
                        System.out.println("La paraula no està a la frase");
                    }
                   break;
                case 12:
                    System.out.println("introduuir paraula a substituir: ");
                    str2 = keyboard.next();

                    System.out.println("Introduir nova paraula: ");
                    word = keyboard.next();

                    if (str.contains(word)) {
                        str.replace(str2, word);
                        System.out.println(str);
                    }
                    else {
                        System.out.println("No hi ha hagut cap substitució");
                    }
                    break;
                case 13:
                    System.out.println("Cadena inicial: ");
                    str2 = keyboard.nextLine();
                    if (str.startsWith(str2)){
                        System.out.println("La cadena de caracters coincideix");
                    }
                    else {
                        System.out.println("La cadena no coincideix");
                    }
                    break;
                case 14:
                    System.out.println("Introduieixi conjunt de caracters: ");
                    str2 = keyboard.nextLine();
                    if (str.toLowerCase().endsWith(str2.toLowerCase())){
                    System.out.println("La cadena acaba amb els caracters instroduits");
                    }
                    else {
                        System.out.println("La cadena no acaba amb els caracters instroduits");
                    }

                    break;
                case 15:
                    System.out.println("Introdueix valor x");
                    num = keyboard.nextInt();
                    System.out.println("Introdueix valor y");
                    num2 = keyboard.nextInt();

                    if (num > -1 && num2 >= num && num < str.length()){
                        System.out.print("[");
                        while (num<=num2) {
                            System.out.print(str.charAt(num));
                            num++;
                        }
                    }
                    System.out.println("]");
                    break;

                default:
                    System.out.println("Incorrecte");

            }

        } while (option != 0);
        keyboard.close();
    }
}