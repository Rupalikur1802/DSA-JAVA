//Given an array of integers nums and an integer target, 
// find the smallest index (0 based indexing) where the target appears in the array. 
// If the target is not found in the array, return -1
package array;
import java.util.Scanner;
public class linear_search {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter array size: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter elements: ");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }


        System.out.println("Enter target element");
        int target=sc.nextInt();

        for(int i=0;i<n;i++)
        {
            if(arr[i] == target)
            {
                
            }
        }
    }
    
}
