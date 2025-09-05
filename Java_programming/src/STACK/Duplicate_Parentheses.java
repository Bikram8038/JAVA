package STACK;

import java.util.Stack;

public class Duplicate_Parentheses {
    public static boolean checkDuplicate( String str){
        Stack<Character> s= new Stack<>();
        int count=0;
        for (int i = 0; i < str.length(); i++) {
            char ch=str.charAt(i);
            if(ch!=')'){
                s.push(ch);
            }
            else {
               while ( s.pop()!='('){
                   count++;
               }
               if(count!=0){
                   return true;
               }
            }
        }

        return true;
    }
    public static void main(String[] args) {
        String str=")((a+b))";
        String str1="((a+b))";
        String str2="(a+(b+c)))";
    }
}
