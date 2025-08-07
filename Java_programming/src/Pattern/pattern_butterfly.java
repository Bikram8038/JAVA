package Pattern;
import java.util.Scanner;

public class pattern_butterfly {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter row : ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {                // upper half part**********************
            for (int j = 1; j <= i; j++) { //first part stars
                System.out.print(" *");
            }
            for (int k =1; k <=2*(n-i); k++) { // spaces
                System.out.print("  ");
            }
            for (int k = 1; k <= i; k++) {  // second part stars
                System.out.print(" *");
            }
            System.out.println();
        }
        // lower half part**********************
        for (int i = n; i >= 1; i--) {   // reverse the loop ***
            for (int j = 1; j <= i; j++) {
                System.out.print(" *");
            }
            for (int k =1; k <=2*(n-i); k++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}

//OUTPUT
//Enter row : 4

//        *             *
//        * *         * *
//        * * *     * * *
//        * * * * * * * *
//        * * * * * * * *
//        * * *     * * *
//        * *         * *
//        *             *
