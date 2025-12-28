package conditional;

import java.util.Scanner;

public class oddeven {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        System.out.print("give the number value: ");
        int number = num.nextInt();
        if (number%2 == 0){
            System.out.println("Number " + number +" is even");
        }else{
            System.out.println("Number " + number + " is odd");
        }
    }
}
