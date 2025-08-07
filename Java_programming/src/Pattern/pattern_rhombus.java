package Pattern;

import java.util.Scanner;

public class pattern_rhombus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n= input.nextInt();
        int i,j,k;
        for ( i = 1; i <=n ; i++) {
            for ( j = 1; j <=n-i ; j++) { //for triangle space
                System.out.print("  ");
            }
            for ( k = 1; k <=n ; k++) { // 4x4 box *
                System.out.print(" *");
            }

            System.out.println();
        }
    }
}

//OUTPUT
//Enter a number : 5
//         * * * * *
//       * * * * *
//     * * * * *
//   * * * * *
// * * * * *