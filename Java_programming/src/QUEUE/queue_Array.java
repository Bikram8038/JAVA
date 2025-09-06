package QUEUE;

public class queue_Array {
     static void arrQueue(){
        static int[] arr;
        static int size;
        static int rear;
        arrQueue(int n){
            arr=new int[n];
            size=n;
            rear=-1;
        }
        public static boolean isEmpty(){
            return rear==-1;
        }
        // add element
         public static void add(int data){
            if(rear==size-1){
                System.out.println("Queue is full");
                return;
            }
            rear=rear+1;
            arr[rear]=data;
         }
         //
    }
    public static void main(String[] args) {

    }
}
