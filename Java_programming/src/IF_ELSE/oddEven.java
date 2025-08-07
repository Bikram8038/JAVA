package IF_ELSE;

import java.util.Scanner;

public class oddEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter a number :");
        int x=input.nextInt();
        if(x%2==0){
            System.out.println("Number is Even");
        }
        else{
            System.out.println(" Odd number");
        }
    }
}
