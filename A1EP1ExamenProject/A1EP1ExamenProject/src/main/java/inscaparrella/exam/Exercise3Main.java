package inscaparrella.exam;


import java.util.Scanner;

public class Exercise3Main {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        String text;
        String str;
        char concret;
        int option;
        int contadormaj = 0;
        int contadormin = 0;
        boolean capicua = false;

        do {
            System.out.println("Introdueix Text");
            text = keyboard.nextLine();

            System.out.println("0.Sortir");
            System.out.println("1. Comptar majuscules i minuscules");
            System.out.println("2. Substituir les vocals per asteriscs");
            System.out.println("3. comprovar si es un palindrom");
            System.out.println("4. Comptar quantes vegades apareix un caracter en conceret");
            System.out.println("introdueix opcio");
            option = keyboard.nextInt();

            switch (option){
                case 0:
                    System.out.println("Tancant");
                    break;
                case 1:
                    contadormaj = 0;
                    contadormin = 0;
                    text = text.replace(" ","");
                    if (!text.isBlank()){
                        for (int i= 0;i < text.length();i++) {
                            if (text.codePointAt(i) <=41 || text.codePointAt(i) <= 90){
                                contadormaj += 1;

                            } else if (text.codePointAt(i) <=97 || text.codePointAt(i) <= 122) {
                                contadormin += 1;
                            }
                        }
                        System.out.println("El text te: ");
                        System.out.println("Majuscules: " + contadormaj);
                        System.out.println("Minuscules: " + contadormin);
                        System.out.println(text);
                    }else {
                        System.out.println("El text esta buit");
                    }
                    break;
                case 2:
                    str = text;
                    for (int i= 0;i < text.length();i++) {
                        str = str.replace("a","*");
                        str = str.replace("e","*");
                        str = str.replace("i","*");
                        str = str.replace("o","*");
                        str = str.replace("u","*");
                        str = str.replace("A","*");
                        str = str.replace("E","*");
                        str = str.replace("I","*");
                        str = str.replace("O","*");
                        str = str.replace("U","*");
                    }
                    System.out.println("Text amb vocals amagades és: "+str);
                    break;
                case 3:
                    text.toLowerCase().replace(" ", "");
                    for (int i = 0; i >= text.length()-1;i++){
                        for (int j = text.length(); j != i ;j--){
                            if (text.codePointAt(j) == text.codePointAt(i)){
                                capicua = true;
                            }
                            else {
                                capicua = false;
                            }
                        }
                    }
                    if (capicua == true){
                        System.out.println("El text és capicua");
                    }
                    else{
                        System.out.println("El text NO és capicua");
                    }
                    break;
                case 4:
                    System.out.println("Introdueix un caracter a buscar");


                    break;
            }
        } while (option != 0);
    }
}
