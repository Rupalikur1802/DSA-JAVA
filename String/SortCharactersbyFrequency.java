package String;



import java.util.*;
public class SortCharactersbyFrequency{
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        String str=sc.nextLine();
        
        HashMap<Character, Integer>map=new HashMap<>();
        
        for(int i=0;i<str.length();i++)
        {
            if(map.containsKey(str.charAt(i)))
            {
                map.put(str.charAt(i), map.get(str.charAt(i)) +1);
            }
            else
            {
                map.put(str.charAt(i),1);
            }
        }
        // for(char key:map.keySet())
        // {
        //     System.out.println(key + " " + map.get(key) + " ");
        // }
        
        for(int i=str.length();i>=1;i--)
        {
            for(char key:map.keySet())
            {
                if(map.get(key) == i)
                {
                    for(int j=0;j<map.get(key);j++){
                        System.out.print(key);
                    }
                }
            }
        }
        /*class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map=new HashMap<>();
        char[] ch = s.toCharArray();
        Arrays.sort(ch);
        
        for(int i=0;i<s.length();i++)
        {
            if(map.containsKey(s.charAt(i)))
            {
                map.put(s.charAt(i),map.get(s.charAt(i)) +1);
            }
            else
            {
                map.put(s.charAt(i),1);
            }
        }
        StringBuilder ans=new StringBuilder();
        for(int i=s.length();i>=0;i--)
        {
            for(char key:map.keySet())
            {
                if(map.get(key)==i)
                {
                    for(int j=0;j<map.get(key);j++)
                    {
                        ans.append(key);
                    }
                }
            }
        }
        
        return ans.toString();

    }
} */
        
    }
}