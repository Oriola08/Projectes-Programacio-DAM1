package CaesarCypherMain.java;

import java.util.Scanner;

public class HackingCaesar {
    static void main(String[] args) {
        char c;
        char lletraMesRepetida;
        int temp;
        int temp1;
        int option = 1;
        int counter = 0;
        int clau = 0;
        int gran = 0;
        String xifrat ="";
        final String LLETRES = "EASIRONTLU";
        Scanner keyboard = new Scanner(System.in);


        while (option != 0) {
            System.out.println("0. Sortir");
            System.out.println("1. Hackejar xifratge");
            option = keyboard.nextInt();

            switch (option) {
                case 0:
                    System.out.println("Tancant");
                case 1:
                    System.out.println("Introdueix cadena de caracters");
                    keyboard.nextLine();
                    xifrat = keyboard.nextLine();

                    for (int i = 0; i <= xifrat.length()-1; i++) {

                        c = xifrat.charAt(i);
                        counter = 0;

                        for (int j = 0; j <= xifrat.length();j++){

                            if (xifrat.charAt(j)-1 == c) {
                                counter += 1;
                            }

                        }
                        if (counter > gran) {
                            gran = counter;
                            lletraMesRepetida = c;
                        }

                    }
                    break;
                default:
                    System.out.println("Valor incorrecte");
                    break;
            }
        }
    }
}
