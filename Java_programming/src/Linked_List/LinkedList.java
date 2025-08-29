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
        System.out.print("NULL");
        System.out.println();
    }
    // remove first
    public void removeFirst(){
        if(head==null){
            System.out.println("linked list is empty!");
            return;
        }
        else if(size==1){
            System.out.println("delete 1st node "+ head.data);
            head=tail=null;
            size=0;
            return;
        }
        System.out.println("delete 1st node "+ head.data);
        size--;
        head=head.next;
    }
    //remove last
    public void removeLast(){
        if(head==null){
            System.out.println("linked list is empty!");
            return;
        } else if (size==1) {
            System.out.println("deleted last node "+ head.data);
            head=tail=null;
            size=0;
            return;
        }
        Node temp=head;
        int i=0;
        while (i<size-2){
            temp=temp.next;
            i++;
        }
        System.out.println("Deleted last node : "+tail.data);
        tail=temp;
        temp.next=null;
        size--;
    }
    //Remove Nth Node by data
    public void removeNthByData(int data){
        if(head==null){
            System.out.println("Linked list is empty!");
            return;
        }
        Node temp=head;
        //delete existing one node
        if(temp.data==data && size==1 ){
            System.out.println("Deleted node! data "+temp.data);
            head=tail=null;
            size--;
            return;
        }
        //delete head node
        if(head.data==data){
            System.out.println("Deleted node! data "+temp.data);
            head=head.next;
            temp.next=null;
            size--;
            return;
        }
        // remaining nodes
        Node prev=head;
        while (temp.data!=data){
            prev=temp;
            temp=temp.next;
        }
        System.out.println("Deleted node! data "+temp.data);
        prev.next=prev.next.next; // *** prev.next.next==temp.next
        temp.next=null;
        size--;
    }
    // delete Nth node from End by index
    public void deleteNthFromEnd(int n){
        if (head==null){
            System.out.println("Linked list is empty!");
            return;
        }
        //calculate size
        int sz=0;
        Node temp=head;
        while (temp!=null){
            sz++;
            temp=temp.next;
        }
        // delete head => n==size
        if(n==sz){
            System.out.println("Deleted node! data "+head.data);
            head=head.next;
            size--;
            return;
        }
        // delete n=size-n+1 node
        int i=1;
        int iToFind=sz-n;
        Node prev=head;
        while(i<iToFind){
            prev=prev.next;
            i++;
        }
        temp=prev.next;
        System.out.println("Deleted node! data "+temp.data);
        prev.next=prev.next.next;
        temp.next=null;
        size--;
    }
    //Search with iterator
    public int Search(int data){
        Node temp=head;
        int idx=0;
        while (temp!=null){
            if (temp.data==data){
                return idx;
            }
            idx++;
            temp=temp.next;
        }
        return -1;
    }
    // Search with recursive
    public int recSearch(int key){
        return helper(head,key);
    }
    public int helper(Node head,int key){
        if(head==null){
            return -1;
        }
        if(head.data==key){
            return 0;
        }
        int idx=helper(head.next,key);
        if(idx==-1){
            return -1;
        }
        return idx+1;
    }
    //print node Reverse Linked List
    public void printReverse(Node head){
        if(head==null){
            return;
        }
       printReverse(head.next);
        System.out.print(head.data+" -> ");
    }
    // Linked List reverse
    public void Reverse(){
        Node prev=null;
        Node curr=tail=head;
        Node next;
        while (curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }
    // find middle node by slow-fast approach
    public Node findMiddle(){
        Node slow=head;
        Node fast=head;
        while (fast!=null && fast.next!=null){
            slow=slow.next; //+1
            fast=fast.next.next; //+2
        }
        return slow;
    }
    //check palindrome
    public boolean checkPalindrome(){
        if(head==null || head.next==null){
            return true;
        }
        //step 1 : find mid
        Node midNode=findMiddle();
        //step 2 : reverse 2nd half
        Node prev=null;
        Node curr=midNode;
        Node next;
        while (curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        Node Right=prev; // right head
        Node Left=head;  // left head
        //step 3 : check left half & right half
        while (Right!=null){
            if(Right.data!=Left.data){
                return false;
            }
            Right=Right.next;
            Left=Left.next;
        }
        return true;
    }

    //Detect a Loop or cycle in a linked list(By Floyd's cycle finding Algorithm(slow,fast))
    public static boolean isCycle(){
        Node fast=head;
        Node slow=head;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }
    // Remove cycle from ll
    public static void removeCycle(){
        //detect cycle;
        Node slow=head;
        Node fast=head;
        boolean cycle=false;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if (fast==slow){
                cycle=true;
                break;
            }
        }
        if (cycle==false){
            return;
        }
        // find meeting point
        slow=head;
        Node prev=null;
        while (slow!=fast){
            prev=fast;
            slow=slow.next;
            fast=fast.next;
        }
        // remove cycle=> last.next=null
        prev.next=null;
    }
    // get middle for merge sort
    private static Node getMid(Node head){
        Node slow=head;
        Node fast=head;
        while (fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    // merge method to mergeSorting
    public Node merge(Node head1,Node head2){
        Node mergeLL=new Node(-1);
        Node temp=mergeLL;
        while (head1!=null || head2!=null) {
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
    public static Node mergeSort(Node head){
        if(head==null || head.next==null){
            return head;
        }
        //find mid
        Node mid=getMid(head);
        //left and right mergesort
        Node rightHead=mid.next;
        mid.next=null;
        try{
            Node newLeft=mergeSort(head);
            Node newRight=mergeSort(rightHead);
        }
        catch (ArrayIndexOutOfBoundsException err){
            System.out.println(" error "+err);
        }

        //merge
        return merge(newLeft,newRight);
    }
    public static void main(String[] args) {
        LinkedList ll=new LinkedList();
         ll.addFirst(3);
         ll.printNode();
         ll.addFirst(6);
         ll.printNode();
         ll.addLast(2);
         ll.printNode();
         ll.addMiddle(3  ,1);
         ll.printNode();

         ll.head=ll.mergeSort(ll.head);
         ll.printNode();

        //check loop
//        head=new Node(1);
//        Node temp=new Node(2);
//        head.next=temp;
//        head.next.next=new Node(3);
//        head.next.next.next=temp;
//        System.out.println(isCycle());
//        removeCycle();
//        System.out.println(isCycle());
    }
}
