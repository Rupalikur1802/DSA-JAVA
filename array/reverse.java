package array;
import java.util.Scanner;
public class reverse 
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter array elemnts");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }

        System.out.println("Enter k value: ");
        int k=sc.nextInt();
        k=k%n;
        
        int start=0;
        int end=k-1;
        while(start<end)
        {
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=arr[temp];
            start++;
            end--;
        }

        start=k;
        end =n-1;
        while(start<end)
        {
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }

        start=0;
        end=n-1;
        while (start<end) {
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
            
        }
        
        System.out.println("Array after rotation");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i] + " ");
        }
    }
    
}
