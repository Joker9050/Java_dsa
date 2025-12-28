package conditional;

import java.util.Scanner;

public class Profitloss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double profit;
        double loss;
        System.out.print("Enter the cost price : ");
        double cp = sc.nextDouble();
        System.out.print("Enter the Selling price : ");
        double sp = sc.nextDouble();
        if(sp>cp){
            profit = sp-cp;
            System.out.println("user is in profit : " + profit);
        }else if(cp>sp){
            loss = cp-sp;
            System.out.println("user is in loss : " + loss);
        }else{
            System.out.println("no profit no loss");
        }
    }
}
