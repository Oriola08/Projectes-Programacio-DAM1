package exerciseiterative.IterativeExercices2;
import java.util.Random;
import java.util.Scanner;
/*

Exercici 5.
Escriu un programa que calculi un valor enter aleatori (analitzar la classe Random) i que vagi demanant
nombres enters a l’usuari fins que l’encerti o consumeixi 20 intents.
En cas que encerti el n´umero, caldr`a avisar-lo de qu`e ha guanyat el joc. En cas contrari, se li mostrar`a
el missatge

*/

public class Exercise5 {
    static void main(String[] args) {
        Random rnd = new Random();
        Scanner keyboard = new Scanner(System.in);
        int numadivinar = rnd.nextInt(51);
        int num = -1;
        boolean guanyat = false;
        System.out.println("Adivina el numero");
        for (int i = 0;i <= 20;i++){
            System.out.print("Quin creus que és: ");
            num = keyboard.nextInt();
            if (num == numadivinar) {
                System.out.println("Has adivinat el numero");
                guanyat = true;
                break;
            }else {
                System.out.println("Incorrecte");
            }
        }
        if (guanyat == false){
            System.out.println("El numero era: " + numadivinar);
        }
    }
}
