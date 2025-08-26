//package Linked_List;
import java.util.*;
public class LinkedList_FrameWork {
    public static void main(String[] args){
        LinkedList<Integer> ll=new LinkedList<>();
        ll.addLast(1);
        ll.addFirst(0);
        ll.addLast(3);
        ll.addAll(2, Collections.singleton(2));
        ll.remove();
        ll.removeLast();
        System.out.println(ll);
    }
}
