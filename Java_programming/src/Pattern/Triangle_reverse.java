package Pattern;
import java.util.Scanner;
public class Triangle_reverse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = input.nextInt();
        int i, j;
        for (i = n; i >= 1; i--) {
            for (j = i; j >= 1; j--) {
                    System.out.print(" *");
            }
            System.out.println();
        }
    }
}

//OUTPUT
//Enter a number : 5
//        * * * * *
//        * * * *
//        * * *
//        * *
//        *
//package Pattern;
//
//import java.util.Scanner;
//
//public class Triangle_reverse {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter a number : ");
//        int n = input.nextInt();
//        int i, j;
//        for ( i = 1; i <=n ; i++) {
//            for ( j = 1; j <=n+1-i ; j++) {
//                System.out.print(" *");
//            }
//            System.out.println();
//        }
//    }
//}
