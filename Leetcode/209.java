package Leetcode;

public class 209 {
    
}

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int start=0;
        int sum=0;
        int minlength=Integer.MAX_VALUE;

        for(int i=0;i<nums.length;i++)
        {
            sum=sum+nums[i];
            while(sum >= target)
            {
                minlength=Math.min(minlength, i-start+1);
                sum=sum-nums[start];
                start++;
            }
        }
        if(minlength == Integer.MAX_VALUE)
        {
            return 0;
        }
        return minlength;
    }
}

/*import java.util.*;
public class Main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        int currsum=0;
        int left=0;
        int maxlength=0;
        
        for(int i=0;i<n;i++)
        {
            currsum=currsum+arr[i];
            
            while(currsum > k)
            {
                currsum=currsum-arr[left];
                left++;
            }
            if(currsum==k)
            {
                maxlength=Math.max(maxlength,i-left+1);
            }
        }
        if(maxlength==0)
        {
            System.out.println("0");
            return;
        }
        System.out.println(maxlength +" ");
    }
} */
