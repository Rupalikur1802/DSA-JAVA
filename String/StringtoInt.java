package String;

public class StringtoInt {
    
}
class Solution {
    public int myAtoi(String s) {
        s=s.trim();
        int sign=1;
       long num=0;
        int start=0;
        if(s.length()==0)
        {
            return 0;
        }
        if(s.charAt(0)== '+')
        {
            start=1;
        }
        else if(s.charAt(0)=='-')
        {
            sign=-1;
            start=1;
        }

        for(int i=start;i<s.length();i++)
        {
            if(s.charAt(i) >='0' && s.charAt(i) <='9')
            {
                num=num*10+(s.charAt(i) - '0');
                 if (sign == 1 && num > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }

                if (sign == -1 && -num < Integer.MIN_VALUE) {
                    return Integer.MIN_VALUE;
                }
            }

            else
            {
                break;
            }
        }
        return (int)(sign*num);
    }
}
