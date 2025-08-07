package Pattern;

import java.util.Scanner;

public class TriangleReverse_mix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = input.nextInt();
        int i, j;
        for ( i = 1; i <=n ; i++) {
            for ( j = 1; j <=n+1-i ; j++) {
                if (i%2==0) System.out.print(" "+j);
                else System.out.print(" "+(char)(64+j));
            }
            System.out.println();
        }
    }
}
