//package LOOPS;
//
//import java.util.Scanner;
//
//public class Factorial_loop {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter number : ");
//        int n = input.nextInt();
//        int fac = 1;
//        for (int i = n; i > 1; i--) {
//            System.out.print(i+" * ");
//            fac *= i;
//        }
//        System.out.print(" => Factorial of number : " + fac);
//    }
//}


// N term,s numbers of factorial
package LOOPS;

import java.util.Scanner;

public class Factorial_loop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = input.nextInt();
        int fac = 1;
        for (int i = 1; i <= n; i++) {
           fac*=i;
            System.out.println(i+" th Factorial of number is :" + fac);
        }
    }
}
