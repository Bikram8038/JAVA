package Pattern;

import java.util.Scanner;

public class Pattern_cross {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n= input.nextInt();
        int  i,j;
        for ( i = 1; i <=n ; i++) {
            for ( j = 1; j <=n ; j++) {
                if(i==j || (i+j)==n+1){
                    System.out.print(" *");
                }
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}

//OUTPUT
//Enter a number : 7
//        *           *
//          *       *
//            *   *
//              *
//            *   *
//          *       *
//        *            *