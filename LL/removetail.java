package LL;

public class removetail {
    static class Node{
        int data;
        Node next;

        Node(int data)
        {
            this.data=data;
            this.next=null;
        }

    }

    private static Node removetail(Node head)
    {
        if((head == null) || (head.next == null))
        {
            return null;
        }
        Node temp= head;
        while (temp.next.next!=null) {
            temp=temp.next;
            
        }
        temp.next=null;
        return head;
    }
   

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next =  new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);

        head=removetail(head);
        while (head!=null) {
            System.out.print(head.data + " ");
            head=head.next;
            
        }
    }
    
}
