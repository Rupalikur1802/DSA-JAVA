import java.util.Scanner;
public class prime {
    static boolean prime(int n)
    {
        if(n<=2)return false;
        for(int i=2;i<n;i++)
        {
            if(n%i==0)return false;
        }
        return true;


    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number : ");
        int n= sc.nextInt();

        prime(n);
        
        if (prime(n)) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }


    }
    
}
