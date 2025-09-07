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
            if(rear==-1 && front==-1){
                front=0;
                rear=0;
                arr[rear]=data;
            }
            else {
                rear = rear + 1;
                arr[rear] = data;
            }
        }
        // remove element
        public static int remove(){
            if(isEmpty()){
                System.out.println("Queue is empty!");
                return -1;
            }
            if(front==rear){
                int deleteItem=arr[front];
                front=-1;
                rear=-1;
                return deleteItem;
            }
            else {
                int deleteItem = arr[front];
                front = (front + 1) % size;
                return deleteItem;
            }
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
            for (int i = front; i <=rear ; i++) {
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        circular_Q q=new circular_Q(4);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(8);
        q.display();
        System.out.println("Delete "+q.remove());
        q.display();
        System.out.println("Delete "+q.remove());
        q.display();
        System.out.println("Delete "+q.remove());
        q.display();
        System.out.println("Delete "+q.remove());
        q.display();
        q.add(8);
        q.display();
    }
}
