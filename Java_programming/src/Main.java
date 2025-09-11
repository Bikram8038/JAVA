import java.lang.*;
import java.util.Scanner;

public class Main {
    static void allcombi(String st,String newst){
        if(st.length()==0){
            System.out.println(newst);
            return;
        }
        for (int i = 0; i < st.length(); i++) {
            char currChar=st.charAt(i);
            String ns=st.substring(0,i)+st.substring(i+1);
            allcombi(ns,newst+currChar);
        }
    }
  public static void main(String[] args){
      Scanner input=new Scanner(System.in);
      System.out.print("Enter : ");
      String str= input.nextLine();
      allcombi(str,"");
  }
}