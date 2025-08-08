// Count total paths in a maze to move (0,0) to (n,m) ; move only right and downward
package Recursion;

import java.util.Scanner;
public class count_Path_matrix_adv {
    static int printCount(int i,int j,int n,int m){
        if(i==n || j==m){ // right up corner & left down corner
            return 0;
        }
        if(i==n-1 && j==m-1){
            System.out.println("(2,2)");
            return 1;
        }
        System.out.print("("+i+","+j+")");
        // for downwards move
        int down= printCount(i+1,j,n,m);
        // for right wards move
        int right= printCount(i,j+1,n,m);
        return down+right;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter row(n): ");
        int n=input.nextInt();
        System.out.print("Enter column(m): ");
        int m=input.nextInt();
        int result=printCount(0,0,n,m);
        System.out.print("Total paths : "+result);
    }
}
