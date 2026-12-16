package exerciseArrays.bloc2;

public class Exercise4 {
    static void main(String[] args) {
        int [] numbers = {12, 25, 8, 34, 17, 42, 9, 15};
        System.out.println(numbers[0]);
        System.out.println(numbers[numbers.length-1]);
        System.out.print("[");
        for (int i = 0; i < numbers.length; i++) {
            if (i % 2 == 0){
                System.out.print(numbers[i] + " ");
            }
        }
        System.out.println("]");
        System.out.print("[");
        for (int i = 0; i < numbers.length; i++) {
            if (i % 2 != 0){
                System.out.print(numbers[i] + " ");
            }
        }
        System.out.println("]");

    }
}
