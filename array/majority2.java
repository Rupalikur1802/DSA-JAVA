package array;

import java.util.*;
public class majority2{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
            
        }
        
        TreeMap<Integer, Integer> map=new TreeMap<>();
        
        for(int i=0;i<n;i++)
        {
            if(map.containsKey(arr[i]))
            {
                map.put(arr[i], map.get(arr[i]) +1);
            }
            else
            {
                map.put(arr[i],1);
            }
        }
        List<Integer>ans=new ArrayList<>();
        for(int key:map.keySet())
        {
            if(map.get(key) > n/3)
            {
                     ans.add(key);
            }
        }
        System.out.println(ans+" ");
    }
}
