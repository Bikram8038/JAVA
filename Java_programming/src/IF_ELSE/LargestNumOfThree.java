package IF_ELSE;

import java.util.Scanner;

public class LargestNumOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 3 numbers : ");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        // a= 2 b=3 c=5
        if(a>b){
            if(a>c){
                System.out.println("A is greater than b and c");
            }
            else // a<c => b<a<c
                System.out.println("C is greater than a and b");
        } else  {  //a<b
            if (b>c){
                System.out.println("B is greater than a and c");
            }   //a<b<c
            else System.out.println("C is greater than a and b");
        }

    }
}
