package QUEUE;
import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
public class Queue_javaPackage {
    public static void main(String[] args) {

        // queue with linked list
//        Queue<Integer> q= new LinkedList<>();

        // queue with ArrayDeque
        Queue<Integer> q=new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);
        while (!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
