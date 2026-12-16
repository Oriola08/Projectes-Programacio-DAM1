package exerciseiterative.IterativeExercices2;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ExerciciExtra {
    static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        float num;
        float iva =1.21f;
        float producte;
        System.out.println("Digues el preu d'un producte: ");
        num = keyboard.nextFloat();
        producte = num * iva;
        System.out.println("El preu del producte amb iva del 21% es de: " + producte);
        System.out.println("quants diners tens");
        num = keyboard.nextFloat();
        if (num>producte) {
            System.out.println("Et retorno " + (num - producte) + "€");
        } else if (num<producte){
            System.out.println("Falten " + (producte - num) + "€");
        } else {
            System.out.println("Pagat");
        }
        System.out.println("Merci per la vostra compra");
    }
}
