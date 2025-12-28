package conditional;

import java.util.Scanner;

public class Divisiblefive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        if(num%5 ==0) System.out.println("Number is didvisible by 5");
        else System.out.println("Number is not divisible by 5");
    }
}
