package Recursion;

import java.util.Scanner;

public class char_transfer {
    static void transfer(String str,char ch,String newstr,int idx, int count){
        if(idx==str.length()){
            for (int i = 0; i <=count ; i++) {
                newstr+=ch;
            }
            System.out.println("New String is : "+newstr);
            System.out.println(count);
            return;
        }
        if(str.charAt(idx)!=ch){
            newstr+=str.charAt(idx);
        }
        else{
            count+=1;
        }
        transfer(str,ch,newstr,idx+1,count);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a word : ");
        String str=input.next();
        System.out.println("Enter a char to put at last : " );
        char ch=input.next().charAt(0);
        String newstr="";
        transfer(str,ch,newstr,0,0);
    }
}
