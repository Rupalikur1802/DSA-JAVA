package array;

import java.util.*;
public class stockBuySell{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        
        int buy=arr[0];
        int maxprofit=0;
        for(int i=1;i<n;i++)
        {
            if(arr[i]<buy)
            {
                buy=arr[i];
            }
            if(arr[i]-buy>maxprofit)
            {
                maxprofit=arr[i]-buy;
            }
            
        }
        System.out.println(maxprofit+" ");
       
        
    }
}
