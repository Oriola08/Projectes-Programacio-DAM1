package inscaparrella.exam;

import java.util.Scanner;

public class Exercise1Main {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        int hora = 0;
        int minut = 0,modhora = 0;
        String meridien = "";

        do {
            System.out.println("Hora: ");
            hora = keyboard.nextInt();
            if (hora !=-1) {
                System.out.println("Minut: ");
                minut = keyboard.nextInt();
                modhora = hora;
                if (hora<11) {
                    meridien = "AM";
                    if(hora==0){
                        modhora = 12;
                    }
                } else{
                    if(minut!=12){
                        modhora =hora-12;
                    }
                    meridien = "PM";
                }
            }
            System.out.printf("%02d:%02d -> %02d:%02d\n",hora,minut,modhora,minut,meridien);
        } while(hora == -1);
    }
}
