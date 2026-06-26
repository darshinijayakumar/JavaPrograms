package labProgram;

import java.util.Scanner;

public class MatrixAddition 
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		int r=sc.nextInt();
		int c=sc.nextInt();
		int a[][]=new int[r][c];
		System.out.println("matrix a");
		for(int i=0;i<r;i++)
			for (int j=0;j<c;j++)
				a[i][j]=sc.nextInt();
		int b[][]=new int[r][c];
		System.out.println("matrix b");
		for(int i=0;i<r;i++)
			for (int j=0;j<c;j++)
				b[i][j]=sc.nextInt();
		int cc[][]=new int[r][c];
		System.out.println("matrix c");
		for(int i=0;i<r;i++)
			for (int j=0;j<c;j++)
				cc[i][j]=a[i][j]+b[i][j];
		for(int i=0;i<r;i++)
		{
			for (int j=0;j<c;j++)
			{
				System.out.print(cc[i][j]+" ");
			}
			System.out.println();
		}
		sc.close();
		
		
	}

}
