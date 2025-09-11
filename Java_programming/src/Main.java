import java.lang.*;
import java.util.Scanner;

public class Main {
    static int count=0;
    static boolean ispossible(char[][] board,int row,int colm){
        //full column
        for (int i =row-1;i>=0;i--) {  // 0 3
            if(board[i][colm]=='Q'){
                return false;
            }
        }

        //full row
        for (int i = colm; i >=0 ; i--) {
            if(board[row][i]=='Q'){
                return false;
            }
        }
        //diagonal left
        for(int i=row-1,j=colm-1;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        //diagonal right
        for (int i =row-1,j=colm+1; i>=0 && j< board.length; i--,j++) {
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }
    static void printallcombi(char[][] board, int row){
        if(row==board.length){
            printBoard(board);
            count++;
            return;
        }
        for (int k = 0; k <board.length; k++) {
            if(ispossible(board,row,k)){
                board[row][k]='Q';
                printallcombi(board,row+1);
                board[row][k]='X';
            }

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
      System.out.println(count);
  }
    static void printBoard(char[][] board){
        System.out.println("-------------------");
        for (int i = 0; i <board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(" "+board[i][j]);
            }
            System.out.println();
        }

    }
}