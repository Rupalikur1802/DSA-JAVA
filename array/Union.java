package array;
import java.util.*;
public class Union {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1=sc.nextInt();
        int arr1[]=new int[n1];

        for(int i=0;i<n1;i++)
        {
            arr1[i]=sc.nextInt();

        }

        int n2=sc.nextInt();
        int arr2[]=new int[n2];

        for(int i=0;i<n2;i++)
        {
            arr2[i]=sc.nextInt();
        }

        int temp[]= new int[n1+n2];
        int k=0;

        for(int i=0;i<n1;i++)
        {
            boolean duplicate = false;
            for(int j=0;j<i;j++)
            {
                if(arr1[i]==arr1[j])
                {
                    duplicate=true;
                    break;
                }

            }
        
            if(!duplicate)
                temp[k++]=arr1[i];
        }
        for(int i=0;i<n1;i++)
        {
            boolean found=false;
            for(int j=0;j<n1;j++)
            {
                if(arr2[i]==arr1[j])
                {
                    found=true;
                    break;
                }
            
            }
            if(!found)
            {
                temp[k++]=arr2[i];
            }
            
        }

        Arrays.sort(temp,0,k);
        System.out.println("Union");
        for(int i=0;i<k;i++)
        {
            System.out.println(temp[i] + " ");
        }

            
        
    }
}


// import java.util.*;
// public class Main{
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         int n1=sc.nextInt();
//         int arr1[]=new int[n1];
//         for(int i=0;i<n1;i++)
//         {
//             arr1[i]=sc.nextInt();
//         }
//         int n2=sc.nextInt();
//         int arr2[]=new int[n2];
//         for(int i=0;i<n2;i++)
//         {
//             arr2[i]=sc.nextInt();
//         }
        
//         TreeSet<Integer>set=new TreeSet<>();
        
//         for(int num:arr1)
//         {
//             set.add(num);
//         }
//         for(int num:arr2)
//         {
//             set.add(num);
//         }
//         System.out.println("After union: ");
        
//         for(int num:set)
//         {
//             System.out.println(num + " ");
//         }
        
//     }
