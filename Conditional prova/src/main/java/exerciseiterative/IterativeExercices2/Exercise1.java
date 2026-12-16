package exerciseiterative.IterativeExercices2;

public class Exercise1 {
    static void main(String[] args) {
        int num = 1;
        while (num >= 1 && num <= 100){
            if (num % 5 == 0){
                System.out.println(num);
            }
            num++;
        }

    }
}
