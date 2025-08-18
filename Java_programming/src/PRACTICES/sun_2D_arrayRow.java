package PRACTICES;

import java.util.Scanner;

public class sun_2D_arrayRow {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the row=column no : ");
        int n= input.nextInt();
        int[][] arr=new int[n][n];
        System.out.println("enter the elements : ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <n; j++) {
                arr[i][j]=input.nextInt();
            }
        }
        System.out.print("want to sum of row no. : ");
        int m=input.nextInt();
        sumElem(arr,n,m);
        display(arr,n);
    }
    public static void sumElem(int[][] arr, int n,int m){
        int sum = 0;
        for (int i = 0; i < n; i++) {
           if (i==m-1){
               for (int j = 0; j <n; j++) {
                   sum+=arr[i][j];
               }
               break;
           }
        }
        System.out.println(" Sum : "+sum);
    }
    public static void display(int[][] arr, int n){
        System.out.println("the elements : ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
