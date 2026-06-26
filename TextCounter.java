package labProgram;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TextCounter
{
	public static void main(String[] args) throws IOException 
	{
		int c=0,l=0,w=0;
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("enter text");
		String line = br.readLine();
		while(line!=null && !line.isEmpty())
		{
			l++;
			c+=line.length();
			String[]words=line.trim().split("\\s+");
			w+=words.length;
			line = br.readLine();					
		}
		System.out.println("char"+ c);
		System.out.println("words"+ w);
		System.out.println("lines"+ l);

		
	}

}
