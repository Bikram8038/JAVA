import java.lang.*;
import java.util.Scanner;

public class Main {
    static void allcombi(String st,String newst){
        if(st.length()==0){
            System.out.println(newst);
            return;
        }

    }
  public static void main(String[] args){
      Scanner input=new Scanner(System.in);
      System.out.print("Enter : ");
      String str= input.nextLine();
      allcombi(str,"");
  }
}