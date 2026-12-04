
package array;
import java.util.*;

public class duplicate {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter sorted array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);

        // Remove duplicates
        int rd = 0;

        for (int i = 1; i < n; i++) {
            if (arr[rd] != arr[i]) {
                rd++;
                arr[rd] = arr[i];
            }
        }

        System.out.println("Array after removing duplicates:");

        for (int i = 0; i <= rd; i++) {
            System.out.print(arr[i] + " ");
        }

        
    }
}




// import java.util.*;

// public class Main{
//     public static void main(String[] args)
//     {
//         Scanner sc= new Scanner(System.in);
//         int n=sc.nextInt();
//         int arr[]=new int[n];
//         for(int i=0;i<n;i++)
//         {
//             arr[i]=sc.nextInt();
//         }
        
//         int rd=0;
//         int count=0;
//         for(int i=1;i<n;i++)
//         {
//             if(arr[rd] != arr[i])
//             {
//                 rd++;
//                 arr[rd]=arr[i];
//                 count++;
//             }
//         }
//         System.out.println(count+1 + " ");
        
//     }
// }