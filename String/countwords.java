package String;

public class countwords {
    public static void main(String[] args) {
        String str = "Hello Java";

        int count = 0;
        boolean inword = false;

        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i) != ' ' && !inword)
            {
                count++;
                inword=true;
            }
            else if(str.charAt(i) == ' ')
            {
                inword=false;
            }
        }
        System.out.println("Number of words = " + count);
    }
    
}
