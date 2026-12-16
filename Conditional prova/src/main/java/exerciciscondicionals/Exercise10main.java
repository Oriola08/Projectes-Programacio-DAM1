package exerciciscondicionals;

import java.util.Scanner;

public class Exercise10main {
    static void main () {
        int num1;
        int num2;
        char operador;
        System.out.println("Introdueix el primer numero: ");
        Scanner keyboard = new Scanner(System.in);
        num1 = keyboard.nextInt();
        System.out.println("Introdueix el segon numero: ");
        num2 = keyboard.nextInt();
        System.out.println("Introdueix l'operador ");
        operador = keyboard.next().charAt(0);
        switch(operador) {
            case '+':
                System.out.println("La suma de "+ num1 + " i " + num2 + " és " + (num1 + num2) );
                break;
            case '-':
                System.out.println("La resta de "+ num1 + " i " + num2 + " és " + (num1 - num2) );
                break;
            case '*':
                System.out.println("La multiplicació de "+ num1 + " i " + num2 + " és " + (num1 * num2) );
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("No es pot fer la operació");
                }
                else {
                    System.out.println("La divisió de " + num1 + " i " + num2 + " és " + (num1 / num2));
                    }
                break;
            case '%':
                System.out.println("El modul de " + num1 + " i " + num2 + " és " + (num1 % num2));
                break;
            default:
                System.out.println("Operació incorrecta");
        }
    }
}
