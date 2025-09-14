import java.lang.*;
import java.util.Scanner;

public class Main {
    static void print(String s){
        System.out.println(s);
        print2(s);
    }
    static void print2(String s){
        System.out.println(s);
        System.out.println(s);
    }
  public static void main(String[] args){
      Scanner input=new Scanner(System.in);
      System.out.print("Enter : ");
      String str= input.nextLine();
      print(str);
  }
}