import java.util.Scanner;
public class sumofN 
{
    static void Sumof(int i, int sum)
    {
        if(i<1)
        {
            System.out.println(sum);
            return;
        }
        Sumof(i-1,sum+i);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter number");
        int n = sc.nextInt();

        Sumof(n,0);
    }
    
}
