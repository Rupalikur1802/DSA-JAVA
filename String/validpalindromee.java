package String;

public class validpalindromee {
    
}
class Solution {
    public boolean isPalindrome(String s) {
        
        

        if(s.length() ==0)
        {
            return true;
        }
        String str=s.toLowerCase();
        int left=0;
        int right=str.length()-1;
        
       
        while(left < right)
        {
            if(!((str.charAt(left) >='0'&& str.charAt(left) <='9') || (str.charAt(left) >='a' && str.charAt(left) <='z')))
            {
                left++;
                continue;
            }
            if(!((str.charAt(right) >='0'&& str.charAt(right) <='9') || (str.charAt(right) >='a' && str.charAt(right) <='z')))
            {
                right--;
                continue;
            }


            if(str.charAt(left) != str.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
