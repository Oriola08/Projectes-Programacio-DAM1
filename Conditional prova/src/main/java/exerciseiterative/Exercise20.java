package exerciseiterative;

import java.util.Scanner;

public class Exercise20 {
    static void main() {
        Scanner teclat = new Scanner(System.in);
        int num,max,min,npos= 0,nneg = 0,spos = 0,counter = 0,sneg = 0;
        num = teclat.nextInt();
        min = num;
        max = num;
        while(num != 0){
            if (num > 0){
                spos++;
                spos += num;

            }else if(num < 0) {
                nneg++;
                sneg += num;
            }
            if (num < min){
                min = num;

            }else if (num > max){
                max += num;
            }
            counter++;
            num = teclat.nextInt();
        }
        System.out.println("Sha llegit un total de " + counter + " nombres");
        System.out.println("El numero mes gran és el " + max);
        System.out.println(" El numero més petit és el " + min);
        System.out.println(" s'han llegit ");
    }
}
