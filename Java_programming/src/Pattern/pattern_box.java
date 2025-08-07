package Pattern;

import java.util.Scanner;

public class pattern_box {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter row : ");
        int n= input.nextInt();
        System.out.print("Enter column : ");
        int m=input.nextInt();
        int  i,j;
        for ( i = 1; i <=n ; i++) {
            for ( j = 1; j <=m ; j++) {
                if(i==1 || i==n || j==1 || j==m) {
                    System.out.print(" *");
                }
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
//OUTPUT
//Enter row : 4
//Enter column : 6
//        * * * * * *
//        *         *
//        *         *
//        * * * * * *