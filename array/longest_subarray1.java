package array;
import java.util.*;
public class longest_subarray1 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();

        }

        System.out.println("Enter k");
        int k=sc.nextInt();
        int maxlen=0;
        for(int i=0;i<n;i++)
        {
            int sum=0;
            for(int j=i;j<n;j++)
            {
                sum=sum+arr[j];
                if(sum==k)
                     maxlen=Math.max(maxlen, j-i+1);
            }
        }
        System.out.println(maxlen);
        
    }
    
}
