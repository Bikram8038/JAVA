package Pattern;

import java.util.Scanner;

public class Triangle_reverse_flip {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number of row : ");
        int n = input.nextInt();
        int i, j, k;
        int nst=n,nsp=0;
        for (  i = 1; i <=n ; i++) {
            for ( j = 1; j <=nsp ; j++) {
                System.out.print("  ");
            }
            for ( k = 1; k <=nst ; k++) {
                System.out.print(" *");
            }
            nsp++;
            nst--;
            System.out.println();
        }
    }
}
//OUTPUT
//Enter a number of row : 5
//        * * * * *
//          * * * *
//            * * *
//              * *
//                *