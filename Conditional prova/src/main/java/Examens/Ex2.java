package Examens;

public class Ex2 {
    static void main(String[] args) {
        int suma_nombres = 0;
        for (int n = 54; n<5000; n += 9) {
            suma_nombres += n;
        }
        System.out.println(suma_nombres);
    }
}
