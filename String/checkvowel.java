package String;

public class checkvowel {

    public static void main(String[] args) {
        String str = "hello";
        
        int vowel=0;
        int consonets=0;
        for(int i=0;i<str.length();i++)
        {
            char ch =str.charAt(i);
            if((ch == 'a') || (ch== 'e') ||(ch== 'i') || (ch== 'o') || (ch== 'u'))
            {
                vowel++;

            }
            else
            {
                consonets++;
            }
            
            
            }
            System.out.println("Vowels are: " +vowel);
            System.out.println("consonets are: " +consonets);
    }
}