package String;

public class palindrome {
    public static void main(String[] args) {
        String str="Rbgwsdbhjwuqt";

        char arr[]= str.toCharArray();

        int left = 0;
        int right = arr.length-1;

        boolean ispalindrome = true;

        while(left < right)
        {
            if(arr[left] != arr[right])
            {
                ispalindrome=false;
                break;
            }
            left++;
            right--;

        }
       if (ispalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        } 
    }
    
}
