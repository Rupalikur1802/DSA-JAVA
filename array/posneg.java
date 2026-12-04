package array;

import java.util.*;
public class posneg{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        
        int ans[]=new int[n];
        int pos=0;
        int neg=1;
        
        for(int i=0;i<n;i++)
        {
            if(arr[i] > 0)
            {
                ans[pos]=arr[i];
                pos+=2;
            }
            else
            {
                ans[neg]=arr[i];
                neg+=2;
            }
        }
        for(int i=0;i<n;i++)
        {
            System.out.println(ans[i] +" ");
        }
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
        
        
        int ans[]=new int[n];
        if(arr[0] < 0)
        {
            int pos=1;
            int neg=0;
            for(int i=0;i<n;i++)
            {
                if(arr[i] >0)
                {
                    ans[pos]=arr[i];
                    pos+=2;
                }
                else
                {
                    ans[neg]=arr[i];
                    neg+=2;
                }
            }
            
        }
        else if(arr[0] > 0)
        {
            int pos=0;
            int neg=1;
            for(int i=0;i<n;i++)
            {
                if(arr[i] >0)
                {
                    ans[pos]=arr[i];
                    pos+=2;
                }
                else
                {
                    ans[neg]=arr[i];
                    neg+=2;
                }
            }
            
        }
        
        for(int i=0;i<ans.length;i++)
        {
            System.out.println(ans[i] +" ");
        }
        
        
    }
} */
