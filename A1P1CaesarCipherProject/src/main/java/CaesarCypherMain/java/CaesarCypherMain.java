package CaesarCypherMain.java;
import java.util.Scanner;

/*
 * Authors
 *
 * Roger Oriola
 *
 */

public class CaesarCypherMain {
    static void main(String[] args) throws InterruptedException { // El  fa que es que si hi ha un error al executar-se el deixi per un altre metode no pel (Try i chatch)
        Scanner keyboard = new Scanner(System.in);

        String pla = "";
        String xifrat = "";
        int option = 1;
        int clau;
        int temp;
        char temp2;
        char temp3;
        boolean especial = false;

        while(option != 0){
            System.out.println("0. Sortir");
            System.out.println("1. Xifrar text");
            System.out.println("2. Desxifrar text");
            System.out.print("Escriu la opció: ");
            option = keyboard.nextInt();

            switch (option) {
                case 0:
                    System.out.print("Tancant Xifrador ");
                    Thread.sleep(1000);
                    for (int i = 0; i < 5; i++) {
                        System.out.print(".");
                        Thread.sleep(1000-(i*250));
                    }
                    break;
                case 1:
                    System.out.print("Cargant Xifrador ");
                    Thread.sleep(1000);
                    System.out.println("");
                    do {
                        System.out.println("Introdueix la clau: ");
                        clau = keyboard.nextInt();
                        if (clau < 1 || clau > 25) {
                            System.out.println("Clau incorrecta");
                        } else {
                            System.out.println("Recorda que la teva clau de desxifratge és " + clau);
                        }
                    } while (clau < 1 || clau > 25);

                    System.out.println("Introdueix el text a xifrar: ");
                    keyboard.nextLine();
                    xifrat = "";
                    pla = keyboard.nextLine().toUpperCase().replace(" ", "");
                    for (int i = 0; i < pla.length(); i++) {
                        temp = (int) pla.charAt(i);
                        temp = temp + clau;
                        temp2 = (char) temp;
                        if (temp2 > 'Z') {
                            temp2 = (char) (temp2 - 26);
                        }
                        xifrat += temp2;
                    }

                    System.out.println("Clau xifrada: " + xifrat);
                    break;

                case 2:

                    do {
                        System.out.println("Introdueix la clau: ");
                        clau = keyboard.nextInt();

                        if (clau < 1 || clau > 25 ) {
                            System.out.println("Clau incorrecta");
                        } else {
                            System.out.println("Recorda que la teva clau de desxifratge és " + clau);
                        }
                    } while (clau < 1 || clau > 25);

                    System.out.println("Introdueix el text a desxifrar: ");
                    keyboard.nextLine();
                    pla = "";
                    xifrat = keyboard.nextLine().toUpperCase().replace(" ", "");
                        for (int i = 0; i < xifrat.length(); i++) {
                            temp = (int) xifrat.charAt(i);
                            temp = temp - clau;
                            temp3 = (char) temp;
                            if (temp3 < 'A') {
                                temp3 = (char) (temp3 + 26);
                            }
                            pla += temp3;
                        }
                    System.out.println(pla);
                    break;
                default:
                    System.out.println("Opció incorrecta");
            }
        }
    }
}
