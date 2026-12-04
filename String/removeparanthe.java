package String;

 import java.util.*;
public class removeparanthe{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Give me input");
        String str=sc.next();
        int count=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)=='(' && count==0)
            {
                count++;
            }
            else if(str.charAt(i)=='(' && count>0)
            {
                System.out.print(str.charAt(i));
                count++;;
            }
            else if(str.charAt(i)==')')
            {
                if(count > 1)
                {
                    System.out.print(str.charAt(i));
                    count--;
                    
                }
                else
                {
                    count--;
                }
                
            }
            
            
        }
    }
} 
/*class Solution {
    public String removeOuterParentheses(String s) {
       int count=0;
       String ans="";
        for(int i=0;i<s.length();i++)
        {
        
            if(s.charAt(i)=='(' && count==0)
            {
                count++;
            }
            else if(s.charAt(i)=='(' && count>0)
            {
                count++;
                
                ans=ans+"(";
            }
            else if(s.charAt(i)==')')
            {
                if(count>1)
                {
                    count--;
                    
                    ans=ans+")";

                }
                else
                {
                    count--;
                }
            }
        }
        return ans;
    }
} */
    

