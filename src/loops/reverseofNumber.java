package loops;

public class reverseofNumber {
    public static void main(String[] args) {
//        reverese of a number
        int n = 1234;
        int rev = 0;
        while(n!=0){
            rev *=10;
            rev += n%10;
            n /=10;
        }
        System.out.println(rev);

    }
}
