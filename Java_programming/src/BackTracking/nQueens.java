package BackTracking;

import java.util.Scanner;

public class nQueens {
    static int count=0;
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
        System.out.println("Possible out comes : "+count);
    }
    public static void putQueen(String[][] board, int row){
        //base case
        if(row== board.length){
            printBoard(board);
            count++;
            return;
        }
        for (int j = 0; j < board.length; j++) {
            if(issafe(board,row,j)){
                board[row][j]=" Q";
                putQueen(board,row+1);
                board[row][j]=" X";
            }
        }
    }
    public static boolean issafe(String[][] board,int row, int colm){
        //case1: Vertical up
        for (int i = row-1; i>=0; i--) {
            if (board[i][colm]==" Q") {
                return false;
            }
        }
        //case2: Diagonal left up
        for (int i = row-1,j=colm-1; i >=0 && j>=0 ; i--,j--) {
            if (board[i][j]==" Q"){
                return false;
            }
        }
        //case3: Diagonal right up
        for (int i = row-1,j=colm+1; i>=0 && j< board.length; i--,j++) {
            if (board[i][j]==" Q"){
                return false;
            }
        }
        return true;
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
