package String;
import java.util.*;
public class isomorphic {
    
    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);
        HashMap<Character, Character>map1=new HashMap<>();
        HashMap<Character, Character>map2=new HashMap<>();
        
        String str1=sc.nextLine();
        String str2=sc.nextLine();
        
        
        if(str1.length() != str2.length())
        {
            System.out.print("False");
            return;
        }
        
        for(int i=0;i<str1.length();i++)
        {
            if(map1.containsKey(str1.charAt(i)))
            {
                if(map1.get(str1.charAt(i)) == str2.charAt(i))
                {
                    continue;
                }
                else
                {
                    System.out.println("false");
                    return;
                }
            }
            else
            {
                map1.put(str1.charAt(i), str2.charAt(i));
            }
            
        }
        
        for(int i=0;i<str2.length();i++)
        {
            if(map2.containsKey(str2.charAt(i)))
            {
                if(map2.get(str2.charAt(i)) == str1.charAt(i))
                {
                    continue;
                }
                else
                {
                    System.out.println("Fahhhh");
                    return;
                }
                
            }
            else
            {
                map2.put(str2.charAt(i), str1.charAt(i));
            }
        }
        
        System.out.println("It is issomoprhic");
        
    }
}