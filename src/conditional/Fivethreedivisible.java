package conditional;

import java.util.Scanner;

public class Fivethreedivisible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        if(num%5 ==0 || num%3 ==0){
            System.out.print("Number is divisible be 5 or 3");
        }else{
            System.out.print("Number is not divisible be 5 or 3");
        }
    }
}
