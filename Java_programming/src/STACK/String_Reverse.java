package STACK;

import java.util.Stack;

public class String_Reverse {
    public static String Reverse(String str){
        Stack<Character> s=new Stack<>();
        int i=0;
        while(i<str.length()){
            s.push(str.charAt(i));
            i++;
        }
        StringBuilder result=new StringBuilder("");
        while (!s.isEmpty()){
            result.append(s.pop());
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String st="Bikram";
        String revStr=Reverse(st);
        System.out.println(revStr);
    }
}
