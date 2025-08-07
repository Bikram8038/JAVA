package Pattern;

import java.util.Scanner;

public class Triangle_mix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n=input.nextInt();
        int i,j;
        for ( i = 1; i <=n ; i++) {
            for ( j = 1; j <=i ; j++) {
                if(i%2==0){
                    System.out.print(" "+(char)(j+64));
                }
                else
                    System.out.print(" "+j);
            }
            System.out.println();
        }
    }
}

//Enter a number : 5
//        1
//        A B
//        1 2 3
//        A B C D
//        1 2 3 4 5