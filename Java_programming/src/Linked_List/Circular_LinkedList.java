package Linked_List;

public class Circular_LinkedList {
    public class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static Node head;
    public static Node tail;

    //add first
    public void addFirst(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
            head.next=newNode;
            return;
        }
        head.next=newNode;
        newNode.next=head;
        head=newNode;
    }
    // print all elements
    public void printNode(){
        if (head==null){
            System.out.println("Linked list is empty");
            return;
        }
        if(head==tail){
            System.out.print("head -> ");
            System.out.print(head.data+" -> head");
            return;
        }
        Node temp=head;
        System.out.print("head ");
        while (temp.next!=head){
            System.out.print(temp.data+" <=> ");
            temp=temp.next;
        }
        System.out.println(" null");
    }
    public static void main(String[] args) {
        Circular_LinkedList cll=new Circular_LinkedList();
        cll.addFirst(5);
        cll.printNode();
    }
}
