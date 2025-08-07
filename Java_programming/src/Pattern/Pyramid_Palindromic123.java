package Pattern;

import java.util.Scanner;

public class Pyramid_Palindromic123 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("enter : ");
        int n= input.nextInt();
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=n-i ; j++) {
                System.out.print("  ");
            }
            for (int j = i; j >=1; j--) {
                System.out.print(j + " ");
            }
            for (int j = 2 ; j <=i ; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
