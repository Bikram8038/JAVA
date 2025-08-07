package Pattern;

import java.util.Scanner;

public class diamond_palindromic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter : ");
        int n = input.nextInt();
        for (int i = 1; i <= n; i++) {  //upper half
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            for (int j = 2; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        for (int i = n-1; i >= 1; i--) {    // lower half  (reverse the loop )*****************************
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            for (int j = 2; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
//OUTPUT
//enter : 3
//        1
//      2 1 2
//    3 2 1 2 3
//      2 1 2
//        1