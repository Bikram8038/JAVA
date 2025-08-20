package BackTracking;

import java.util.Scanner;

public class nQueens {
    public static void putQueen(String[][] board, int row){
        //base case
        if(row== board.length){
            printBoard(board);
            return;
        }
        for (int j = 0; j < board.length; j++) {
            board[row][j]=" Q";
            putQueen(board,row+1);
            board[row][j]=" X";
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter row no. : ");
        int n= input.nextInt();
        String[][] board=new String[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j]=" X";
            }
        }
        putQueen(board,0);
    }
    public static void printBoard(String[][] board){
        System.out.println("______________Board______________");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }
}
