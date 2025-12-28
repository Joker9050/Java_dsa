package loops;

public class factorialnumber {
    public static void main(String[] args) {
//        factorial of a number
        int n = 3;
        int fact =1;
        for(int i = 1; i<=n; i++){
            fact *= i;
        }
        System.out.println(fact);
    }
}
