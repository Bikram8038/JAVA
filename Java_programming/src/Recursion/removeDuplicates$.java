package Recursion;

import java.util.Scanner;

public class removeDuplicates$ {
    public static boolean[] map=new boolean[26];
    // a-a=0 ; b-a=1 ; c-a=2 ; d-a=3 ; e-a=4 ..........25
    static void removeChar(String str,int idx,String newstr){
        if(idx==str.length()){
            System.out.println("New String is : "+ newstr);
            return;
        }
        char currchar=str.charAt(idx);
        if(map[currchar-'a']==false){
            newstr+=currchar;
            map[currchar-'a']=true;
        }
        removeChar(str,idx+1,newstr);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a string without space and lower case : ");
        String str= input.nextLine();
        removeChar(str,0,"");
    }
}
