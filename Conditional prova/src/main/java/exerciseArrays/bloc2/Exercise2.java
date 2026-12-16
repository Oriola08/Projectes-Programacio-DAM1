package exerciseArrays.bloc2;

public class Exercise2 {
    static void main(String[] args) {
        float [] temperatures = {18.5f, 21.3f, 19.8f, 23.1f, 25.6f, 22.4f, 20.2f};
        System.out.print("[");
        for (int i = 0; i <temperatures.length; i++) {
            System.out.print(temperatures[i] + " ");
        }
        System.out.println("]");
        System.out.print("[");
        for (int i = temperatures.length - 1; i >= 0; i--) {
            System.out.print(temperatures[i] + " ");
        }
        System.out.print("]");
    }
}
