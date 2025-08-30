package Linked_List;

public class doublyLL {
    public static class Node{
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
    // add first
    public void addfirst(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
            return;
        }
        else {
            newNode.data=data;
            newNode.next=head;
            newNode.prev=null;
            head=newNode;
        }
    }
    // print all elements
    public void printNode(){
        if (head==null){
            System.out.println("Linked list is empty");
        }
        Node temp=head;
        while (temp!=head){
            System.out.print("-> "+temp.data);
            temp=temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        doublyLL dll=new doublyLL();
    }
}
