package STACK;

import java.util.Stack;

public class Duplicate_Parentheses {
    public static boolean checkDuplicate( String str){
        Stack<Character> s= new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch=str.charAt(i);
            if(ch==')'){    // closing brackets
                int count=0;
                while ( s.pop()!='('){ // given string always valid , not use ')' in first
                    count++;
                }
                if(count<1) {
                    return true; //it has duplicate
                }
            }
            else { // add element in stack
                s.push(ch);
            }
        }

        return false;
    }

    public static void main(String[] args) {
        String str="((a+b))";
        String str1="(a+b)";
        String str2="((a+(b+c)))";
        System.out.println("Is Duplicate = "+checkDuplicate(str1));
    }
}
