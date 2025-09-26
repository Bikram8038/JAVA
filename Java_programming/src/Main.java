import java.lang.*;
//import java.util.Scanner;

public class Main {
  public static void main(String[] args){
//      Scanner input=new Scanner(System.in);
      int i=0,m=2,flag=0;
      while(i!=20){
          for(int j=2;j<m;j++){
              if(m%j==0)
              {
                  flag=1;
                  break;
              }
          }
          if(flag==0) {
              System.out.println( m + " Is prime");
          }
          else
              System.out.println(m+ " Not prime");
          m++;
          i++;
          flag=0;
      }
  }
}