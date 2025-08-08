package Recursion;

import java.util.Scanner;

public class occurance_1st_last {
    public static int first=-1;
    public static int last=-1;
    static void occurance(String str,int idx,char ch){
        if(idx==str.length()-1){
            System.out.println("first position of "+ch +" is : "+first );
            System.out.println("last Position of "+ch +" is :"+last);
            return;
        }
        if(str.charAt(idx)==ch){ //ababba ; b
          if(first==-1){
              first=idx;
          }
          else{
              last=idx;
          }
        }
        occurance(str,idx+1,ch);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("enter a string : ");
        String str= input.nextLine();
        System.out.print("Enter a letter : ");
        char ch=input.next().charAt(0);
        occurance(str,0,ch);
    }
}
