package Linked_List;

public class Zik_Zak_LL {
    public static Node head;
    public static Node tail;
    // Create first Node
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    // add elements
    public void addFirst(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
            return;
        }
        else {
            newNode.data=data;
            newNode.next=head;
            head=newNode;
        }
    }
    //Print all element
    public void printAll(){
        if (head==null){
            System.out.println("Linked list is empty");
        }
        Node temp=head;
        System.out.print("Head");
        while (temp!=null){
            System.out.print(" -> " + temp.data);
            temp=temp.next;
        }
        System.out.println(" -> null");
    }
    public void zigzag(){
        //find mid
        Node slow=head;
        Node fast=head.next;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node mid=slow;
        //reverse 2nd half
        Node curr=mid.next;
        mid.next=null;
        Node prev=null;
        Node next;
        while (curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        Node left =head;
        Node right=prev;

        // alt merge - zig-zag merge
        Node nextL,nextR;
        while(left!=null && right!=null){
            nextL=left.next;
            left.next=right;
            nextR=right.next;
            right.next=nextL;

            left=nextL;
            right=nextR;
        }
    }
    public static void main(String[] args) {
        Zik_Zak_LL ll=new Zik_Zak_LL();
        ll.addFirst(6);
        ll.addFirst(5);
//        ll.printAll();
        ll.addFirst(4);
//        ll.printAll();
        ll.addFirst(3);
//        ll.printAll();
        ll.addFirst(2);
//        ll.printAll();
        ll.addFirst(1);
        ll.printAll();
        ll.zigzag();
        ll.printAll();
    }
}
