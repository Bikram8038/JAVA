package Pattern;

import java.util.Scanner;

public class pattern2 {
    public static void main(String[] args) {
        Scanner input1 = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = input1.nextInt();
        int i, j;
        for (i = 1; i <= n; i++) {
            for (j = 1; j <= n; j++) {
                System.out.print(" "+i);
            }
            System.out.println();
        }
    }
}

//OUTPUT
//Enter a number : 5
//        1 1 1 1 1
//        2 2 2 2 2
//        3 3 3 3 3
//        4 4 4 4 4
//        5 5 5 5 5