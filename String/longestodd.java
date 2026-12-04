package String;
import java.util.*;
public class longestodd {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        
        int start=0;
        int end=str.length()-1;
        while(start < str.length() && str.charAt(start)=='0')
        {
            start++;
        }
        while((str.charAt(end) - '0' )% 2==0)
        {
            end--;
        }
        while(start <= end)
        {
            System.out.print(str.charAt(start));
            start++;
        }
    }
}
/*class Solution {
    public String largestOddNumber(String num) {
        int end=-1;
        int start=0;
        StringBuilder ans=new StringBuilder();
        for(int i=num.length()-1;i>=0;i--)
        {
            if((num.charAt(i) - '0') %2 != 0)
            {
                end=i;
                break;
            }
        }
        if(end==-1)
        {
            return "";
        }
        while(start <num.length() && num.charAt(start)== '0')
        {
            start++;
        }
        for(int i=start;i<=end;i++)
        {
            ans.append(num.charAt(i));
           
        }
        return ans.toString();
    }
} */

