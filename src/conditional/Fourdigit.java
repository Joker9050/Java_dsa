package conditional;

import java.util.Scanner;

public class Fourdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        if((num>999 && num<10000)){
            System.out.println("number is four digit number");
        }else{
            System.out.println("number is not four digit number");
        }
    }
}
