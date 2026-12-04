import java.util.Scanner;
public class namentimes{
    static void printname(int i, int n)
    {
        if(i>n)
            return;
        System.out.println("Hellllloooo");
        printname(i+1,n);
        
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int N = sc.nextInt();
        
        printname(1,N);
        
    }
}