package proves;

import java.util.Random;
import java.util.Scanner;

public class CalcularDNI {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        Random random = new Random();
        String[] lletres = {"T","R","W","A","G","M","Y","F","P","D","X","B","N","J","Z","S","Q","V","H","L","C","K","E"};
        String dnilletra;
        String dniComplet;
        int num;
        int dniIntroduit;
        int opcio = 1;

        while (opcio != 0) {
            System.out.println("1. Buscar i verificar Lletra");
            System.out.println("2. Validar DNI");
            System.out.println("3. Crear nou DNI");
            System.out.println("0. Sortir");

            opcio = keyboard.nextInt();

            switch (opcio) {
                case 1:
                    System.out.println("Introdueix el numero del teu DNI: ");
                    dniIntroduit = keyboard.nextInt();
                    dnilletra = lletres[dniIntroduit % 23];
                    dniComplet = String.format("%08d", dniIntroduit) + dnilletra;

                    if (dniComplet.matches("\\d{8}[A-Z]")) {
                        System.out.println("El DNI és correcte, la lletra és la " + dnilletra
                                + " i el DNI complet és " + dniComplet);
                    } else {
                        System.out.println("El DNI no és vàlid");
                    }
                    break;

                case 2:
                    System.out.println("Introdueix el teu DNI");
                    dniComplet = keyboard.next().trim();

                    if (!dniComplet.matches("\\d{8}[A-Za-z]")) {
                        System.out.println("Format incorrecte");
                        break;
                    }

                    dnilletra = dniComplet.substring(8);
                    int numero = Integer.parseInt(dniComplet.substring(0, 8));
                    String lletraCorrecta = lletres[numero % 23];

                    if (dnilletra.equalsIgnoreCase(lletraCorrecta)) {
                        System.out.println("DNI vàlid");
                    } else {
                        System.out.println("La lletra correcta seria " + lletraCorrecta);
                    }
                    break;

                case 3:
                    num = random.nextInt(100000000);
                    String lletra = lletres[num % 23];
                    System.out.println("DNI generat: " + String.format("%08d", num) + lletra);
                    break;

                case 0:
                    System.out.println("Adéu!");
                    break;

                default:
                    System.out.println("Opció incorrecta");
            }
        }
    }
}