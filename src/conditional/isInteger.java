package conditional;

import java.util.Scanner;

public class isInteger {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the value : ");
        double num = sc.nextDouble();
        int n = (int)num;
        if(num-n>0) System.out.println("number is not integer");
        else System.out.println("Number is integer");
    }
}
