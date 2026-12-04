package array;

public class LongestRepeatingCharacterReplacement {
    

/*class Solution {
    public int characterReplacement(String s, int k) {
        int freq[]=new int[26];
        int maxlength=0;
        int left=0;
        int ans=0;
        for(int i=0;i<s.length();i++)
        {
            freq[s.charAt(i)-'A']++;
            maxlength=Math.max(maxlength,freq[s.charAt(i)-'A']);

            while((i-left+1) - maxlength > k)
            {
                freq[s.charAt(left)-'A']--;
                left++;
            }

            ans=Math.max(ans,i-left+1);
        }
        return ans;
    }
    
} */
    public static void main(String[] args) {
        String s="ABAB";
        int k=2;
        int result=characterReplacement(s,k);
        System.out.println(result);
    }

 HashSet<Character> set=new HashSet<>();

        int count=0;
        int left=0;
        int maxlength=0;
        for(int i=0;i<s.length();i++)
        {
            while(set.contains(s.charAt(i)))
            {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(i));
            maxlength=Math.max(maxlength,i-left+1);
        } 
        
    }
    return maxlength;
}        
