package Linked_List;

public class create1Node {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static create1Node.Node head;
    public static Node tail;
    public static int size=0;

    public static void main(String[] args) {
        create1Node ll=new create1Node();
        ll.addFirst(3);
//        ll.printNode();
        ll.addFirst(6);
//        ll.printNode();
        ll.addFirst(2);
//        ll.printNode();
        ll.addFirst(3);
        ll.addFirst(8);
        ll.printNode();
        ll.head=ll.mergeSort(head);
        ll.printNode();

    }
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
    public Node getMid(Node head){
        Node slow=head;
        Node fast=head.next;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    // merge method to mergeSorting
    public Node merge(Node head1,Node head2){
        Node mergeLL=new Node(-1);
        Node temp=mergeLL;
        while (head1!=null && head2!=null) {
            if (head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }
        while (head1!=null){
            temp.next=head1;
            head1=head1.next;
            temp=temp.next;
        }
        while (head2!=null){
            temp.next=head2;
            head2=head2.next;
            temp=temp.next;
        }
        return mergeLL.next;
    }
    //mergeSort in linked list
    public Node mergeSort(Node head){
        if(head==null || head.next==null){
            return head;
        }
        //find mid
        Node mid=getMid(head);

        Node rightHead=mid.next;
        mid.next=null;

        //left and right mergesort
        Node newLeft=mergeSort(head);
        Node newRight= mergeSort(rightHead);

        //merge
        return merge(newLeft,newRight);
    }
        public void printNode(){
            if(head==null){
                System.out.println("Linked List in empty!");
                return;
            }
            create1Node.Node temp=head;
            while (temp!=null){
                System.out.print(temp.data+" -> ");
                temp=temp.next;
            }
            System.out.print("NULL");
            System.out.println();
        }

    }

