package exerciseiterative;

public class Exercise19 {
    static void main() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int x = 1; x <= i; x++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
