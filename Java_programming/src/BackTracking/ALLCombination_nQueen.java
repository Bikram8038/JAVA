// print the total ways of n number of queen of nXn board.
package BackTracking;

import java.util.Scanner;

public class ALLCombination_nQueen {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter row no. : ");
        int n= input.nextInt();
        String[][] board=new String[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <n; j++) {
                board[i][j]=" X";
            }
        }
        nQueen(board,0);
    }
    public static void nQueen(String[][] board, int row){
        if(row== board.length){
            printBoard(board);
            return;
        }
        for (int i = 0; i < board.length; i++) {
            board[row][i]=" 👑";
            nQueen(board,row+1);
            board[row][i]=" X";
        }
    }
    public static void printBoard(String[][] b){
        System.out.println("__________________Board__________________");
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b.length; j++) {
                System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }
    }
}
