package array;


import java.util.*;
public class TopkFreq{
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
        
        HashMap<Integer,Integer>map=new HashMap<>();
        
        for(int i=0;i<n;i++)
        {
            if(map.containsKey(arr[i]))
            {
                map.put(arr[i],map.get(arr[i]) +1);
            }
            else
            {
                map.put(arr[i],1);
            }
        }
        
        int ans[]=new int[k];
        for(int i=0;i<k;i++)
        {
            int maxfreq=0;
            int element=0;
            for(int key:map.keySet())
            {
                if(map.get(key) > maxfreq)
                {
                    maxfreq=map.get(key);
                    element=key;
                }
                
            }
            ans[i]=element;
            map.remove(element);
        }
        for(int i=0;i<k;i++)
        {
            System.out.println(ans[i] +" ");
        }
    }
}
