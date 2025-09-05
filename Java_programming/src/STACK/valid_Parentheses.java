package STACK;

import java.util.Stack;

public class valid_Parentheses {
    public static boolean isValid(String str){
        Stack<Character> s=new Stack<Character>();
        for (int i = 0; i < str.length(); i++) { //  time complexity O(n)
            char ch=str.charAt(i);
            if (ch=='(' || ch=='{' || ch=='['){   // opening brackets
                s.push(ch);
            }
            else{
                if(s.isEmpty() && ( ch==')' || ch=='}' || ch==']')){ // close brackets in first
                    return false;
                }
                if( (s.peek()=='(' && ch==')')||
                    (s.peek()=='{' && ch=='}')||
                    (s.peek()=='[' && ch==']')
                ){
                   s.pop();
                }
                else{
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str="({()}[])";
        boolean result=isValid(str);
        System.out.println(result);
    }
}
