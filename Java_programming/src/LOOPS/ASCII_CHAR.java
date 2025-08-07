package LOOPS;

import java.util.Scanner;

public class ASCII_CHAR {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int i = 33;
        while (i!=124) {
            char a = (char) i;
            System.out.println(i + " " + a);
            i++;
        }
    }
}
