package Arrays;

import java.util.Scanner;

public class inout_2Darray {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter num of row(n) & column(m) : ");
        int n= input.nextInt();
        int m= input.nextInt();
        int[][] arr=new int[n][m];
        System.out.println(" enter data : ");
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <m ; j++) {
                arr[i][j]=input.nextInt();
            }
            System.out.println();
        }
        System.out.println(" your data : ");
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
