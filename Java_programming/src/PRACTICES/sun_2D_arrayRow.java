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
    }
}
