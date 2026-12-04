import java.util.Scanner;
public class ntoone{
    static void printtimes(int i, int N)
    {
        if(i<1)
            return;
        
        System.out.println(i);
        printtimes(i-1,N);
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number : ");
        int n = sc.nextInt();
        
        printtimes(n,n);
        
    }
}