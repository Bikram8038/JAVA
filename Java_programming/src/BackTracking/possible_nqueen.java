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
        possNqueen(board,0);
    }
    public static void possNqueen(char[][] board, int row){
        if(row==board.length){
            printBoard(board);
            return;
        }
        for (int j = 0; j < board.length; j++) {
            board[row][j]='Q';
            possNqueen(board,row+1);
            board[row][j]='X';
        }
    }
    public static void printBoard(char[][] board){
        System.out.println("_______________BOARD___________________");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(" "+board[i][j]);
            }
            System.out.println();
        }
    }
}
