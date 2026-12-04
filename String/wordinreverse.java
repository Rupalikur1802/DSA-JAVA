package String;
 import java.util.*;
public class wordinreverse {
   

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str=sc.nextLine();
        
        int start=0;
        int end =str.length()-1;
        while(end>=0 && str.charAt(end)==' ')
        {
            end--;
        }
        for(int i=end;i>=0;i--)
        {
            
            if(str.charAt(i) !=' ')
            {
                continue;
            }
            else 
            {
                for(int j=i+1;j<=end;j++)
                {  
                    System.out.print(str.charAt(j));
                }
                end=i-1;
                System.out.print(" ");
            }
            
        }
        while(start < str.length() && str.charAt(start) ==' ')
        {
            start++;
        }
    
        for(int k=start;k<=end;k++)
        {
            System.out.print(str.charAt(k));
        }
        
    }
}
/*class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String str[]=s.split("\\s+");
        StringBuilder ans=new StringBuilder();

        for(int i=str.length-1;i>=0;i--)
        {
            ans.append(str[i]);
            if(i!=0)
            {
                ans.append(" ");
            }
        }
        return ans.toString();
    }
} */

