package QUEUE;

public class Queue_LinkedList {
    public static class Node{
        int data;
        Node next;
        Node(int n){
            this.data=n;
            this.next=null;
        }
    }
    public static Node head=null;
    public static Node tail=null;

    public static class QueueLL{
        public static boolean isEmpty(){
            return head==null && tail==null;
        }

        //add element
        public static void add(int data){
            Node newNode=new Node(data);
            if(head==null){
                head=tail=newNode;
                return;
            }
            tail.next=newNode;
            tail=newNode;
//            tail.next=null;
        }
        // delete element
        public static int remove(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            int front=head.data;
            if(tail==head){
                head=tail=null;
            }
            else{
                head=head.next;
            }

            System.out.println("delete : "+front);

            return front;
        }
        // peek element
        public static int peek(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            return head.data;
        }
        public static void display(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return;
            }
            Node temp=head;
            System.out.print("Head -> ");
            while (temp!=tail){
                System.out.print( temp.data+" -> ");
                temp=temp.next;
            }
            System.out.println(temp.data+" -> Tail");
        }
    }
    public static void main(String[] args) {
        QueueLL q=new QueueLL();
        q.display();
        q.add(1);
        q.add(2);
        q.add(3);
        q.display();

        q.remove();
        q.display();
        q.remove();
        q.display();
        q.remove();
        q.display();
    }
}
