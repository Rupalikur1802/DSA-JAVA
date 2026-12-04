package String;
import java.util.*;
public class prefixlongest {
        public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String arr[]=new String[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextLine();
        }
        
        Arrays.sort(arr);
        for(int i=0;i<arr[0].length();i++)
        {
            if(arr[0].charAt(i) == arr[n-1].charAt(i))
            {
                System.out.print(arr[0].charAt(i));
            }
            else{
                break;
            }
            
        }
    }
}
/*class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        StringBuilder ans=new StringBuilder();
        int n=strs.length;
        for(int i=0;i<strs[0].length();i++)
        {
            if(strs[0].charAt(i) == strs[n-1].charAt(i))
            {
                ans.append(strs[0].charAt(i));
            }
            else
            {
                break;
            }
        }
        return ans.toString();
    }

} */