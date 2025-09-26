import java.lang.*;
import java.util.Scanner;

public class Main {
  public static void main(String[] args){
      Scanner input=new Scanner(System.in);
      System.out.print("Enter : ");
      int n=input.nextInt();
      int m=0;
      while(n>0){
          int lst=n%10; // 154%10= 4 , 5 , 1
          m=m*10; // 0 , 40 , 450
          m+=lst;//  4 , 45 , 451
          n=n-lst;// 150
          n/=10;  // 15
      }
      System.out.println(m);
  }
}