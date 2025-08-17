package PRACTICES;

import java.util.Scanner;

public class pattern1 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter number of rows : ");
        int n=input.nextInt();
        System.out.print("Enter number of columns : ");
        int m=input.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(i==0 || i==n-1 || j==0 || j==m-1){
                    System.out.print(" *");
                }
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}
