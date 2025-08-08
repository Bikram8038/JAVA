// print the all subsequence of String
package Recursion;


import java.util.HashSet;
import java.util.Scanner;

public class subSequence {
    static void printSub(String str,int idx,String newStr, HashSet<String> set){
        if(idx==str.length()){
            if(set.contains(newStr)){  // if exist substring in set
                return;
            }
            else{ // add string
                System.out.println(newStr);
                set.add(newStr);
                return;
            }
        }
        char currchar=str.charAt(idx);
        printSub(str,idx+1,newStr+currchar,set);
        printSub(str,idx+1,newStr,set);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a string : ");
        String str= input.next();
        HashSet<String> set= new HashSet<>();
        printSub(str,0,"",set);
    }
}
