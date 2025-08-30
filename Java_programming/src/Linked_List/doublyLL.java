package Linked_List;

public class doublyLL {
    public class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    // add first
    public void addfirst(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
            size++;
            return;
        }
        else {
            newNode.data=data;
            newNode.next=head;
            newNode.prev=null;
            head.prev=newNode;
            head=newNode;
            size++;
        }
    }
    //remove first
    public int removeFirst(){
        if(head==null){
            System.out.println("Linked list is empty!");
            return Integer.MIN_VALUE;
        }
        if(head.next==null){
            System.out.println("Deleted data : "+head.data);
            head=tail=null;
            System.out.println("Now, Linked list is empty!");
            size--;
            return Integer.MIN_VALUE;
        }
        System.out.println("Deleted data : "+head.data);
        Node temp=head;
        head=temp.next;
        temp.next=null;
        head.prev=null;
        size--;
        return temp.data;
    }
    // reverse linked list
    public void reverseLL(){
        if(head==null){
            System.out.println("Linked list is empty!");
            return;
        }
        Node curr=head;
        Node prev=null;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            curr.prev=next;
            prev=curr;
            curr=next;
        }
        head=prev;
    }
    // print all elements
    public void printNode(){
        if (head==null){
            System.out.println("Linked list is empty");
        }
        Node temp=head;
        System.out.print("head ");
        while (temp!=null){
            System.out.print(temp.data+" <=> ");
            temp=temp.next;
        }
        System.out.println(" null");
    }
    public static void main(String[] args) {
        doublyLL dll=new doublyLL();
        dll.addfirst(5);
        dll.addfirst(4);
        dll.addfirst(3);
        dll.addfirst(2);
        dll.addfirst(1);
        System.out.println("Size : "+size);
        dll.printNode();
        dll.reverseLL();
        dll.printNode();
    }
}
