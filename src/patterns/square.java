package patterns;

import java.util.Scanner;

public class square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=n; j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        // printing numbers in rows
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=n; j++){
//                System.out.print(j);
//            }
//            System.out.println();
//        }

        // priniting abc in rows
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=n; j++){
//                System.out.print((char)(j+64));
//            }
//            System.out.println();
//        }

//        small abcd in row
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=n; j++){
//                System.out.print((char)(j+96));
//            }
//            System.out.println();
//        }

//        same number in a row
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=n; j++){
//                System.out.print(i);
//            }
//            System.out.println();
//        }

//        same ABCD in a row
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=n; j++){
//                System.out.print((char)(i+64));
//            }
//            System.out.println();
//        }

//        same abcd in a row
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){

                if(i%2!=0){
                    System.out.print((char)(i+96));
                }else{
                    System.out.print((char)(i+64));
                }
            }
            System.out.println();
        }
    }
}
