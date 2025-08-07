package Pattern;

import java.util.Scanner;

public class Triangle_swap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = input.nextInt();
        int i, j;
        for (i = 1; i <= n; i++) {
            for (j = 1; j <=n-i; j++) { // for space print
                System.out.print(" #");
            }
            for (int k = 1; k <= i; k++) {  // for * print
                System.out.print(" *");
            }
            System.out.println();
        }
//  ---------Another method -------
//        for (i = 1; i <= n; i++) {
//            for (j = 1; j <=n; j++) {
//                if((j+i)>n){
//                    System.out.print(" *");
//                }
//                else System.out.print("  ");
//            }
//            System.out.println();
//        }
    }
}

//OUTPUT
//Enter a number : 5
//                  *
//                * *
//              * * *
//            * * * *
//          * * * * *