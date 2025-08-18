package PRACTICES;

import java.util.Scanner;

public class matrix_transpose {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter number of row(n) : ");
        int n= input.nextInt();
        System.out.print("Enter column(m) : ");
        int m=input.nextInt();
        int[][] arr=new int[n][m];
        int[][] transArr=new int[m][n];

        System.out.println("Enter Elements : ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j]=input.nextInt();
            }
        }
        display(arr,n,m);
        transpose(arr,transArr,n,m);
        display(transArr,m,n);
    }
    public static void transpose(int[][] arr,int[][] transArr, int n,int m){
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                transArr[i][j]=arr[j][i];
            }
        }
    }
    public static void display(int[][] arr, int n,int m){
        System.out.println("Elements : ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
