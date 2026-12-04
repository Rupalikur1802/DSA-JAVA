package array;

import java.util.*;
public class sort012{

/* 
int start=0,mid=0,end=nums.length-1;
        while(mid<=end)
        {
            if(nums[mid]==0)
            {
                int temp=nums[mid];
                nums[mid]=nums[start];
                nums[start]=temp;
                start++;
                mid++;

            }
            else if(nums[mid]==1)
            {
                mid++;
                continue;
            }
            else if(nums[mid]==2)
            {
                int temp=nums[mid];
                nums[mid]=nums[end];
                nums[end]=temp;
                end--;
            }
        }*/


//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int arr[]=new int[n];
//         for(int i=0;i<n;i++)
//         {
//             arr[i]=sc.nextInt();
//         }
        
//         TreeMap<Integer, Integer>map=new TreeMap<>();
        
//         for(int i=0;i<n;i++)
//         {
//             if(map.containsKey(arr[i]))
//             {
//                 map.put(arr[i],map.get(arr[i])+1);
//             }
//             else
//             {
//                 map.put(arr[i],1);
//             }
            
//         }
        
//         for(int key:map.keySet())
//         {
//             for(int i=0;i<map.get(key);i++)
//             {
//                 System.out.println(key +" ");
//             }
//         }
//     }
// }