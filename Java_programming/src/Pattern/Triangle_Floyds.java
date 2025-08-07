package Pattern;

import java.util.Scanner;

public class Triangle_Floyds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = input.nextInt();
        int i, j,a=1;
        for ( i = 1; i <=n ; i++) {
            for ( j = 1; j <= i ; j++) {
                System.out.print(" "+a);
                if(a<10) System.out.print(" ");
                a++;
            }
            System.out.println();
        }
    }
}
//OUTPUT
//Enter a number : 5
//        1
//        2  3
//        4  5  6
//        7  8  9  10
//        11 12 13 14  15
