package array;

import java.util.*;
public class leader{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        
        List<Integer>ans=new ArrayList<>();
        int max=0;
        for(int i=arr.length-1;i>=0;i--)
        {
            if(arr[i] > max)
            {
                max=arr[i];
                ans.add(max);
            }
        }
        for(int i=ans.size()-1;i>=0;i--)
        {
            System.out.print(ans.get(i) +" ");
        }
        
        
    }
}
