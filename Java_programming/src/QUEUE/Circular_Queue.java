package QUEUE;

public class Circular_Queue {
    static class circular_Q{
        static int[] arr;
        static int rear;
        static int front;
        static int size;
        circular_Q(int n){
            arr=new int[n];
            size=n;
            rear=-1;
            front=-1;
        }
        static boolean isEmpty(){
            return (rear==-1 && front==-1);
        }
        // add elements
        public static void add(int data){
            if((rear+1)%size==front){
                System.out.println("Queue is full ");
                return;
            }
            if(front==-1){
                front=0;
            }
            rear =(rear+1)%size;
            arr[rear] = data;
        }
        // remove element
        public static int remove(){
            if(isEmpty()){
                System.out.println("Queue is empty!");
                return -1;
            }

            int deleteItem=arr[front];

            if(front==rear){// remove last element
                front=rear=-1;
            }
            else { // remove other elements
                front = (front + 1) % size;
            }

            return deleteItem;
        }
        //peek element
        public static int peek(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[front];
        }
        //display element
        public static void display(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return;
            }
            int i=front;
            while (i!=rear){
                System.out.print(arr[i] + " ");
                i=(i+1)%size;
            }
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args) {
        circular_Q q=new circular_Q(4);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);

        q.add(8); // queue is full
        q.display();

        System.out.println("Delete "+q.remove());
        q.display();
        System.out.println("Delete "+q.remove());
        q.display();

        q.add(5);
        q.add(6);
        q.display();
    }
}
