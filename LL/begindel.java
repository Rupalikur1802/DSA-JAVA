import java.util.*;
public class begindel{
    static class Node{
        int data;
        Node next;
        
        Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        int n=sc.nextInt();
        int e=sc.nextInt();
        
        
        Node head =new Node(e);
        Node temp=head;
        for(int i=0;i<n-1;i++)
        {
            e=sc.nextInt();
            temp.next=new Node(e);
            temp=temp.next;
        }
        temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data + " ");
            temp=temp.next;
        }
        
        head=head.next;
        System.out.println("After deletion");
        while(head!=null)
        {
            System.out.println(head.data + " ");
            head=head.next;
        }
        
        
        
    }
}
















// import java.util.*;
// public class Main{
//     static class Node{
//         int data;
//         Node next;
        
//         Node(int data)
//         {
//             this.data=data;
//             this.next=null;
//         }
        
//     }
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int e=sc.nextInt();
        
//         Node head=new Node(e);
//         Node temp=head;
        
//         for(int i=0;i<n-1;i++)
//         {
//             e=sc.nextInt();
//             temp.next=new Node(e);
//             temp=temp.next;
//         }
//         temp=head;
//         while(temp!=null)
//         {
//             System.out.println(temp.data + " ");
//             temp=temp.next;
//         }
        
//         if(head.data%2==0)
//         {
//             head=head.next;
//         }
//         temp=head;
//         while(temp !=null && temp.next!=null)
//         {
//             if(temp.next.data%2==0)
//             {
//                 temp.next=temp.next.next;
//             }
//             else
//             {
//                 temp=temp.next;
//             }
//         }
        
//         while(head!=null)
//         {
//             System.out.println(head.data + " ");
//             head=head.next;
//         }
        
        
        
        
        
//     }
// }












