import java.util.Scanner;
public class palindrome{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number for check palindrome: ");
        int num = sc.nextInt();
        int reverse=0;
        
        int dup=num;
        while(num > 0)
        {
            int number = num %10;
            num=num/10;
            reverse=(reverse*10)+number;
        }
        if(dup==reverse)
            System.out.println("True");
        else
            System.out.println("False");
    }
}