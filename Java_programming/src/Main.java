import java.lang.*;
import java.util.Scanner;

public class Main {
    static boolean ispossible(char[][] board,int row,int colm){
        //full row
        for (int i = 0; i <board.length -1; i++) {  // 0 3
            if(board[row][i]=='Q'){
                return false;
            }
        }
        //full column
//        for (int i = 0; i < board.length; i++) {
//            if(board[i][colm]=='Q'){
//                return false;
//            }
//        }
        // angle
//        for (int i = 0,j=0; i < ; i++) {
//
//        }
        return true;
    }
    static void printallcombi(char[][] board, int row){
        if(row==board.length){
            printBoard(board);
            return;
        }
        for (int k = 0; k <board.length; k++) {
            board[row][k]='Q';
            printallcombi(board,row+1);
            board[row][k]='X';
        }
    }

  public static void main(String[] args){
      Scanner input=new Scanner(System.in);
      System.out.println("Enter number of queen : ");
      int n= input.nextInt();
      char[][] board=new char[n][n];
      for (int i = 0; i < n; i++) {
          for (int j = 0; j < n; j++) {
              board[i][j]='X';
          }
      }
      printallcombi(board,0);
  }
    static void printBoard(char[][] board){
        for (int i = 0; i <board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(" "+board[i][j]);
            }
            System.out.println();
        }
    }
}