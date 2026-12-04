package LL;
//k=1 means delete head
//k=2 means delete 2nd node
public class removeposition {
    static class Node{
           int data;
           Node next;
           
        Node(int data)
        {
            this.data=data;
            this.next=null;
        }

    }
    public static Node deletek(Node head, int k)
    {
        
    }

    public static void main(String[] args) {
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        head.next.next.next.next=new Node(50);

        Node temp=head;

        while (temp!=null) {
            System.out.print(temp.data + " ");
            temp=temp.next;
            
        }
    }
    
}
