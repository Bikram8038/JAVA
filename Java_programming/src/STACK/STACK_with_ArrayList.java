package STACK;

import java.util.ArrayList;

public class STACK_with_ArrayList {
    static class Stack{
        static ArrayList<Integer> list =new ArrayList<>();
        public static boolean isEmpty(){
            return list.size()==0;
        }
        //push elements
        public static void push(int n){
            list.add(n);
        }
        // pop elements
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top= list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }
        //peek
        public static int peek(){
            if (isEmpty()){
                return -1;
            }
            return list.get(list.size()-1);
        }
    }

    public static void main(String[] args) {
        Stack s=new Stack();
        s.push(6);
        s.push(5);

        while (!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }

}
