package labProgram;
import java.util.Scanner;

public class PrimeNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		System.out.println("prime number :");
		for (int i=2;i<=n;i++)
		{
			boolean isprime = true;
			for (int j=2;j<=i/2;j++)
			{
				if (i%j==0)
				{
					isprime=false;
					break;
				}
			}
			if(isprime)
			{
				System.out.println(i+" ");
			}
		}
		sc.close();
		
		
	}

}
