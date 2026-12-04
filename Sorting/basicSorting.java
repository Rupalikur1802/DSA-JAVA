package Sorting;


// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
public class basicSorting 
{
    public static void main(String[] args) 
    {
         Scanner sc= new Scanner(System.in);
         System.out.println("Enter size of an array: ");
         int n = sc.nextInt();
         
         int[] arr = new int[n];
         
         System.out.println("Enter ele: ");
         for(int i=0;i<n;i++)
         {
             arr[i]=sc.nextInt();
             
         }
         
        //  for(int i=0;i<n-1;i++)
        //  {
        //      for(int j=0;j<n-i-1;j++)
        //      {
        //          if(arr[j] > arr[j+1])
        //          {
        //              int temp = arr[j+1];
        //              arr[j+1]=arr[j];
        //              arr[j]=temp;
                     
        //          }
        //      }
        //  }
        
        
        
        
        // for(int i=0;i<n-1;i++)
        // {
        //     int mid=i;
        //     {
        //         for(int j=i+1;j<n;j++)
        //         {
        //             if(arr[j] < arr[mid])
        //             {
        //                 mid=j;
        //             }
        //         }
        //         int temp=arr[mid];
        //         arr[mid]=arr[i];
        //         arr[i]=temp;
        //     }
        // }
        
        //Insertion sort
        for(int i=1;i<n-1;i++)
        {
            int j=i;
            while(j>0 && arr[j-1] > arr[j])
            {
                int temp = arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;
                j--;
            }
            
        }
        
        
         System.out.println("Sorted array: ");
         for(int i=0;i<n;i++)
         {
             System.out.println(arr[i] + "");
         }

    }
}
    