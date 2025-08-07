package Pattern;

import java.util.Scanner;

public class triangle_pyramid {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number of row : ");
        int row = input.nextInt();
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= row - i + 1; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                if (k % 2 == 0) {
                    System.out.print("  ");
                } else System.out.print(" " + i);
            }
            System.out.println();
        }
    }
//------------Method 2-------------------------------
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter a number of row : ");
//        int n = input.nextInt();
//        int i, j, k;
//        int nsp=n-1, nst=1;   //nsp = number of space : nst = number of star
//        for (i = 1; i <= n; i++) {
//            for (j = 1; j <= nsp; j++) { //for  space start
//                System.out.print("  ");
//            }
//            for (k = 1; k <=nst; k++) {  // for the starts start
//                System.out.print(" *");
//            }
//            nsp--;  // each line space decreases
//            nst+=2; // each line add Start +2
//            System.out.println();
//        }
//    }
}

//OUTPUT
//Enter a number of row : 5
//         *
//       * * *
//     * * * * *
//   * * * * * * *
// * * * * * * * * *