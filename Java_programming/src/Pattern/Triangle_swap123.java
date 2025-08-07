package Pattern;

import java.util.Scanner;

public class Triangle_swap123 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = input.nextInt();
        int i, j;
        for (i = 1; i <= n; i++) {
            int a=1;
            for (j = 1; j <= n; j++) {
                if ((j + i) > n) {
                    System.out.print(" "+a);
                    a++;
                } else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
//OUTPUT
//Enter a number : 5
//                1
//              1 2
//            1 2 3
//          1 2 3 4
//        1 2 3 4 5