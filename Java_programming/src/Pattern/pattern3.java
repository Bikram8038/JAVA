package Pattern;

import java.util.Scanner;

public class pattern3 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter a number : ");
            int n = input.nextInt();
            int i, j;
            for (i = 1; i <= n; i++) {
                for (j = 1; j <= n; j++) {
                    System.out.print(" "+j);
                }
                System.out.println();
            }
        }
    }

    //OUTPUT
//    Enter a number : 4
//        1 2 3 4
//        1 2 3 4
//        1 2 3 4
//        1 2 3 4