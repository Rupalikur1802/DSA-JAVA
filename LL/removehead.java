package LL;

public class removehead {
    static class Node{
        int data;
        Node next;
        Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    public static Node removehead(Node head)
    {
        if(head == null)
        {
            return null;
        }
        return head=head.next;

    }
    

    

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next=new Node(50);

        head=removehead(head);
        Node temp=head;

         while (temp!=null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
            
        }
        

       
    }
    
}
