import java.util.Scanner;
public class simple{

    public static int calsum (int n1, int n2)
    {
        int sum = n1 + n2;
        return sum;


    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers: ");
        int n1 = sc.nextInt();
        int n2 =  sc.nextInt();

        

       int sum = calsum(n1, n2);
       System.out.println(sum);

    }
}