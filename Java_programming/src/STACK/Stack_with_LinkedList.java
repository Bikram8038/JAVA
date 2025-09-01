package STACK;

public class Stack_with_LinkedList {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
     static class Stack1{
        static Node head=null;

        // check stack is empty
        public static boolean isEmpty(){
            return head==null; // return 0 or 1
        }

        // push element
        public void push(int data){
            Node newNode=new Node(data);
            if(isEmpty()){
                head=newNode;
                return;
            }
            head.next=newNode;
            head=newNode;
        }

        // pop element
        public int pop(){
            if (isEmpty()){
                return -1;
            }
            int top= head.data;
            Node temp=head;
            head=head.next;
            temp.next=null;
            return top;
        }

        //peek element
        public int peek(){
            if (isEmpty()){
                return -1;
            }
            return head.data;
        }
    }

    public static void main(String[] args) {
        Stack1 sl=new Stack1();
        sl.push(1);
        sl.push(2);
        sl.push(3);
        sl.push(4);
        sl.push(5);
        while(!sl.isEmpty()){
            System.out.println(sl.peek());
            sl.pop();
        }
    }
}
