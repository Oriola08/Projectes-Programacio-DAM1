package Random;

import java.util.Random;

public class Randomain {
    static void main() {
        Random rand = new Random();
        int r;
        r = rand.nextInt(100);
        System.out.println("Valor aleatori: " + r);
    }
}