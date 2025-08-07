package Pattern;

import java.util.Scanner;

public class pattern5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n= input.nextInt();
        int i,j;
        for (i = 0; i<n ; i++) {
            for (j = 0;  j<n ; j++) {
                System.out.print(" "+(char)(i+65));
            }
            System.out.println();
        }
    }
}
