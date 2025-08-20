package BackTracking;

import java.util.Scanner;

public class ALLCombination_nQueen {
    public static void printBoard(String[][] b,int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter row no. : ");
        int n= input.nextInt();
        String[][] board=new String[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <n; j++) {
                board[i][j]="_";
            }
        }
        printBoard(board,n);
    }
}
