import java.util.Scanner;
public class count_digit
{
	public static void main(String[] args) 
	{
	    Scanner sc = new Scanner(System.in);
		int count=0;
		System.out.println("enter number");
		int num = sc.nextInt();
		while(num>0)
		{
		    int number=num%10;
		    count++;
		    num=num/10;
		}
		System.out.println("Count: "+ count);
	
	}
}
