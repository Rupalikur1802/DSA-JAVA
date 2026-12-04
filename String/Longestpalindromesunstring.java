package String;

public class Longestpalindromesunstring {
    
}
class Solution {
    public String longestPalindrome(String s) {
        
        int maxlength=0;
        int length=0;
        int start=0;
        int end=0;
        for(int i=0;i<s.length();i++)
        {
            for(int j=i;j<s.length();j++)
            {
                boolean palindrome=true;
                int left=i;
                int right=j;

                while(left < right)
                {
                    if (s.charAt(left) != s.charAt(right))
                    {
                        palindrome=false;
                        break;
                     }  
                     left++;
                     right--;
                }
                
                if(palindrome)
                {
                    length=j-i+1;

                    if(length > maxlength)
                    {
                        maxlength=length;
                        start=i;
                        end=j;
                    }
                 }

            }
            

        }
        StringBuilder ans=new StringBuilder();
        for(int k=start;k<=end;k++)
        {
            ans.append(s.charAt(k));
        }
        return ans.toString();
    }
}
