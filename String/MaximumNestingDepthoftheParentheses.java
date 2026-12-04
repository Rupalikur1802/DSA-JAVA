package String;


import java.util.*;
public class MaximumNestingDepthoftheParentheses{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int count=0;
        int max=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)=='(')
            {
                count++;
                if(count>max)
                {
                    max=count;
                }
             }
            else if(str.charAt(i)==')')
            {
                count--;
            }
        }
        System.out.println(max +" ");
        
    }
    
}