package array;
import java.util.*;

public class kadanes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int currsum=0;
        int maxsum=0;

        for(int i=0;i<n;i++)
        {
            currsum=Math.max(arr[i], currsum+arr[i]);
            maxsum=Math.max(currsum,maxsum);
        }
        System.out.println(maxsum +" ");
    }
}
