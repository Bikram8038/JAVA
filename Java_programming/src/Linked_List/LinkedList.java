package Linked_List;

public class LinkedList {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;

    public void addFirst(int data){
        Node newNode=new Node(data); //create a new node
        if(head==null){ // if Linked list is empty
            head=tail=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    public void addLast(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;
    }
    public void printNode(){
        if(head==null){
            System.out.println("Linked List in empty!");
            return;
        }
        Node temp=head;
        while (temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        LinkedList ll=new LinkedList();
         ll.addFirst(2);
         ll.printNode();
         ll.addFirst(1);
         ll.printNode();
         ll.addLast(3);
         ll.printNode();
    }
}
