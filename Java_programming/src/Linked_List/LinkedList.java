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
    public static int size=0;

    // add first
    public void addFirst(int data){
        Node newNode=new Node(data); //create a new node
        size++;
        if(head==null){ // if Linked list is empty
            head=tail=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    //add last
    public void addLast(int data){
        Node newNode=new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;
    }
    // add middle
    public void addMiddle(int idx,int data){
        if(idx==0){
            addFirst(data);
            return;
        }
        Node newNode=new Node(data);
        size++;
        Node temp = head;
        int i=0;
        while (i<idx-1){
            temp=temp.next;
            i++;
        }
        newNode.next=temp.next;
        temp.next=newNode;

    }
    //print size of linked list
//    public void printSize(){
//        Node temp=head;
//        while (temp!=null){
//            size+=1;
//            temp=temp.next;
//        }
//        System.out.println("linked list size : "+size);
//    }
    // display node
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
         ll.addMiddle(3  ,5);
         ll.printNode();
//         ll.printSize();
        System.out.println("linked list size : "+size);
    }
}
