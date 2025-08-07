package Pattern;

import java.util.Scanner;

public class pattern_StarDiamond {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number of row : ");
        int n = input.nextInt();
        int i, j, k;
        int nsp = n/2, nst = 1;
        for (i = 1; i <= n; i++) {
            for ( j = 1; j <=nsp ; j++) {
                System.out.print("  ");
            }
            for ( k = 1; k <=nst ; k++) {
                System.out.print(" *");
            }
            if(i<n/2+1){
                nsp--;
                nst+=2;
            }
            else {
                nsp++;
                nst-=2;
            }
            System.out.println();
        }
    }
}
//OUTPUT
//Enter a number of row : 5
//        *
//      * * *
//    * * * * *
//      * * *
//        *
