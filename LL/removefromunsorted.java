package LL;

import java.util.HashSet;

public class removefromunsorted {
    public class Solution {
	
	public static LinkedListNode<Integer> removeDuplicates(LinkedListNode<Integer> head) {

        HashSet<Integer> set=new HashSet<>();

        LinkedListNode temp=head;
        
        LinkedListNode curr=head;

        while(temp!=null)
        {
            if(set.contains(temp.data))
            {
                curr.next=temp.next; 
                temp=temp.next;  
            }
            else
            {

                set.add((Integer) temp.data);
                curr=temp;
                temp=temp.next;
            }
        }
        return head;
    
	}

}
}
