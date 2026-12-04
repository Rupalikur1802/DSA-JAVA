import java.util.Scanner;

public class armstrong{
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        
        System.out.println("Enter number: ");
        int num = sc.nextInt();
        
        int sum=0;
        int reverse=0;
        int dup=num;
        
        while(num > 0)
        {
            int number = num % 10;
            sum = sum +(number * number * number);
            num = num / 10;
            reverse = (reverse * 10 )+number;
        }
        if(dup == sum)
            System.out.println("True");
        else
            System.out.println("False");
    }
}