package exerciseArrays.bloc1;

public class Exercise1 {
    static void main() {
        final int SIZE = 5;
        int mynumbers[] = new int [SIZE];
        mynumbers[0] = 37;
        mynumbers[1] = 67;
        mynumbers[2] = 21;
        mynumbers[3] = 127-50;
        mynumbers[4] = 20;
        System.out.print("[");
        for (int i = 0;i < mynumbers.length;i++){
            System.out.print(mynumbers[i]);
            System.out.print(" ");
        }
        System.out.println("]");
    }


}
