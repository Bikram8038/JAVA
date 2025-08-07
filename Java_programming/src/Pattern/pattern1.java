package Pattern;

import java.util.Scanner;

public class pattern1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number rows : ");
        int n= input.nextInt();
        System.out.print("Enter a number columns : ");
        int m= input.nextInt();
        int i,j;
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}
//Enter a numbers row : 6
//Enter a numbers column : 5
//        * * * * *
//        * * * * *
//        * * * * *
//        * * * * *
//        * * * * *
//        * * * * *