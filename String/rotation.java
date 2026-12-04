package String;

import java.util.*;
public class rotation{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        
        String str=sc.nextLine();
        String goal=sc.nextLine();
        
        if(str.length() != goal.length())
        {
            System.out.println("False");
            return;
        }
        String full=str+str;
        
        if(full.contains(goal))
        {
            System.out.println("True");
            
        }
        else
        {
            System.out.println("False");
        }
        
    }
}
 {
    
}
