package Pattern;

import java.util.Scanner;

public class Triangle_pascal {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = input.nextInt();
        for (int i = 0; i <= n; i++) {
            for (int l=n-i; l>=0 ; l--) { // for spaces
                System.out.print("   ");
            }
            for (int j = 0; j <= i; j++) {
                int x = fact(i) / (fact(j) * fact(i - j));
                System.out.print("     "+x);
            }
            System.out.println();
        }
    }
    public static int fact(int a) {
        if (a == 0 || a == 1) return 1;
        return a * fact(a - 1);
    }
}
//OUTPUT
//Enter a number : 5
//                      1
//                   1     1
//                1     2     1
//             1     3     3     1
//          1     4     6     4     1
//       1     5     10     10     5     1
