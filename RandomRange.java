package labProgram;

import java.util.Random;
import java.util.Scanner;

public class RandomRange 
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		Random rand = new Random();
		System.out.println("lower limit:");
		int low =sc.nextInt();
		System.out.println("upper limit:");
		int high =sc.nextInt();
		int value=low+rand.nextInt(high-low+1);
		System.out.println(value);
		int range = high - low;
		if(value<low+range/4)
			System.out.println("lower quarter");
		else if(value<low+range/2)
			System.out.println("lower-middle ");
		else if(value<low+3*(range/4))
			System.out.println("upper middle");
		else 
			System.out.println("upper quarter");
		
	}

}
