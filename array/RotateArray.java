
package array;
// import java.util.Scanner;

// public class rotate_K {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.err.println("Enter size of an array: ");
//         int n = sc.nextInt();

//         int arr[]=new int[n];

//         System.out.println("Enter elements:");
//         for(int i=0;i<n;i++)
//         {
//             arr[i]=sc.nextInt();

//         }

//         System.out.println("Enter k: ");
//         int k=sc.nextInt();
        


//     }
    
// }


import java.util.Scanner;

public class RotateArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value of k: ");
        int k = sc.nextInt();

        k = k % n;
        // Reverse entire array
        int start = 0;
        int end = n - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        

        // Reverse first k elements
        start = 0;
        end = k - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

        // Reverse remaining elements
        start = k;
        end = n - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        

        System.out.println("Array after right rotation:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        
    }
}