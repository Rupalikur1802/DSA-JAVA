


    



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
//         Node head=new Node(10);
//         head.next=new Node(20);
//         head.next.next=new Node(30);
//         head.next.next.next=new Node(40);

//         Node temp=head;
//         while(temp!=null)
//         {
//             System.out.print(temp.data +" ");
//             temp=temp.next;
//         }
//     }
// }




//Ceation of LL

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
//             System.out.print(temp.data+" ");
//             temp=temp.next;
//         }
//     }
// }


//how many data divisble by 2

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
//         int count=0;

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
//             System.out.print(temp.data +" ");
//             if(temp.data %2==0)
//             {
//                 count++;
//             }
//             temp=temp.next;
//         }
//         System.out.println("");
//         System.out.println(count+" ");
//     }
// }

//Search element in LL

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
//             System.out.print(temp.data+" ");
           
//             temp=temp.next;
//         }

//         int search=sc.nextInt();
//         temp=head;
//         while(temp!=null)
//         {
//             if(temp.data==search)
//             {
//                 System.out.println("Found");
//                 return;
//             }
            
//             temp=temp.next;
//         }
//         System.out.println("Not found");
         
        

       
//     }
// }


//Insert at begin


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
        
//         public static void main(String[] args)
//         {
//             Scanner sc=new Scanner(System.in);
            
//             int n=sc.nextInt();
//             int e=sc.nextInt();

//             Node head=new Node(e);
//             Node temp=head;

//             for(int i=0;i<n-1;i++)
//             {
//                 e=sc.nextInt();
//                 temp.next=new Node(e);
//                 temp=temp.next;
//             }

//             temp=head;
//             while(temp!=null)
//             {
//                 System.out.print(temp.data+  " ");
//                 temp=temp.next;
//             }
//             System.out.println("");
//             temp=head;

//             Node temp1=new Node(60);

//             head=temp1;
//             temp1.next=temp;

//             while(temp1!=null)
//             {
//                 System.out.print(temp1.data+" ");
//                 temp1=temp1.next;
//             }


//         }
// }


//Insert in middle

import java.util.*;
public class all{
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
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int e=sc.nextInt();

        Node head=new Node(e);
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
            System.out.print(temp.data +" ");
            temp=temp.next;
        }
        System.out.print(" ");
        int count=n;
        temp=head;
        Node temp1=new Node(80);
        for(int i=0;i<(count-1)/2;i++)
        {
            temp=temp.next;
        }

        temp1.next=temp.next;
        temp.next=temp1;
        temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data +" ");
            temp=temp.next;
        }
    }
}

}






































