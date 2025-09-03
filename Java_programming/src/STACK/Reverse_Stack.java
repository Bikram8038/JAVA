package STACK;

import java.util.Stack;

public class Reverse_Stack {
    public static void addBottom(Stack<Integer> stk,int data){
        if(stk.isEmpty()){
            stk.push(data);
            return;
        }
        int top=stk.pop();
        addBottom(stk,data);
        stk.push(top);
    }
    public static void ReverseStack(Stack<Integer> stk){
        if(stk.isEmpty()){
            return;
        }
        int top=stk.pop();
        ReverseStack(stk);
        addBottom(stk,top);
    }
    public static void main(String[] args) {
        Stack<Integer> stk=new Stack<>();
        stk.push(1);
        stk.push(2);
        stk.push(3);
        stk.push(4);
        stk.push(5);

        ReverseStack(stk);
        while (!stk.isEmpty()){
            System.out.println(stk.pop());
        }
    }
}
