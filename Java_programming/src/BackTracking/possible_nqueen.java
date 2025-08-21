//check if problem can be solved & print only 1 solution to N Queens Problem
package BackTracking;

import java.util.Scanner;

public class possible_nqueen {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter row no. : ");
        int n= input.nextInt();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'X';
            }
        }
        n
    }
}
