package String;

public class stringcompression {
    
}
class Solution {
    public int compress(char[] chars) {
        int write=0;
        int count=1;

        for(int i=1;i<=chars.length;i++)
        {
            if(i<chars.length && chars[i]==chars[i-1])
            {
                count++;
            }
            else
            {
                chars[write++]=chars[i-1];

                if(count>1)
                {
                    String s=String.valueOf(count);

                    for(int j=0;j<s.length();j++)
                    {
                        chars[write++]=s.charAt(j);
                    }
                }
                count=1;
            }
        }
        return write;
    }
}
