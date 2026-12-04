package array;
import java.util.Scanner;
public class missing_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array: ");
        int n = sc.nextInt();
        int arr[]=new int[n-1];
        System.out.println("Enter elements ");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }

        int sum=0;
        for(int i=0;i<n-1;i++)
        {
            sum=sum+arr[i];
        }

        int actual_sum= n*(n+1)/2;

        int missing=actual_sum-sum;

        System.out.println("Missing number is: " + missing);
    }
    
}
