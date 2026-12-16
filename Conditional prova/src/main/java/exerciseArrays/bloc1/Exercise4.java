package exerciseArrays.bloc1;

public class Exercise4 {
    static void main(String[] args) {
        int [] temperatures = {18 , 21 , 25 , 19 , 23};
        temperatures[0] = 20;
        temperatures[2] = 30;
        temperatures[4] = 15;
        temperatures[temperatures.length] = 15;
        System.out.println("[");
        for (int i = 0; i< temperatures.length;i++){
            System.out.println(temperatures[i] + " ");
        }
        System.out.println("]");
    }
}
