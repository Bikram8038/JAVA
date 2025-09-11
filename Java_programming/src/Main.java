import java.lang.*;
import java.util.Scanner;

public class Main {

    static void printallcombi(int n, char[][] board, int i, int j){
        if(i==board.length){
            printBoard(board);
            return;
        }
        j=0;
        while (j!=board.length){
           if(ispossible()){
               board[i][j]='Q';
               j++;
           }
        }

        printallcombi(n,board,i+1,j);
    }
    static void printBoard(char[][] board){
        for (int i = 0; i <board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(" "+board[i][j]);
            }
            System.out.println();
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
      printallcombi(n,board,0,0);
  }
}