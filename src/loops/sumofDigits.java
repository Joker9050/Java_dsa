package loops;

public class sumofDigits {
    public static void main(String[] args) {
        // sum of digits;
        int n = 123;
        int sum = 0;
        while(n !=0){
            sum += n%10;
            n /=10;
        }
        System.out.println(sum);
    }
}
