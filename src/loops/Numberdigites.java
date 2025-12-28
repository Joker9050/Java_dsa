package loops;

import java.util.Scanner;

public class Numberdigites {
    public static void main(String[] args) {
        // number of digits in a number
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int count =0;
        while(temp !=0){
            temp /= 10;
            count++;
        }
        System.out.println(count);
    }
}
