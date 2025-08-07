package Pattern;

import java.util.Scanner;

public class Triangle_Binary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = input.nextInt();
        int i, j;
        for (i = 1; i <= n; i++) {
            for (j = 1; j <= i; j++) {
                if((i+j)%2==0) System.out.print(" 1");
                else System.out.print(" 0");
            }
            System.out.println();
        }
    }
}
