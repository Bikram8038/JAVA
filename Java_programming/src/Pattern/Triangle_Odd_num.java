package Pattern;

import java.util.Scanner;

public class Triangle_Odd_num {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = input.nextInt();
        int i, j;
        for ( i = 1; i <=n ; i++) {
            for ( j = 1; j <= i ; j++) {
                 System.out.print(" "+(2*j-1));
            }
            System.out.println();
        }
    }
}

//OUTPUT
//Enter a number : 5
//        1
//        1 3
//        1 3 5
//        1 3 5 7
//        1 3 5 7 9