//Array List : insert:O(n)  Search:O(1) , Suitable for the search
//Linked List :  insert:O(1)  Search:O(n)  , sitable for the insert in middle, variable sixe, non contiguous 
//LL used in Stack and Queue
package LL;

public class LLBaisc {
    static class Node{
       int data;
       Node next;

        Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }

    
    public static void main(String[] args) {
         int[] arr={2, 5, 6, 8};
         Node Y = new Node(arr[3]);
         System.out.println(Y.data);

    }
    
}
