package FileOperation;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FindNoOfWordInTextFile {

	public static void main(String[] args) throws IOException
	{
		String filepath ="C:\\Users\\Dhananjay Sarak\\Downloads\\API\\Input.txt";
		BufferedReader buffer = new BufferedReader(new FileReader(filepath));
		String line;
		int words =0;
		int character=0;
		int whitespace=0;
		while((line=buffer.readLine())!=null)
		{
			character += line.length();
			String[] array=line.split(" ");
			words +=array.length;
			whitespace =words-1;
			
			
			
		}
		
		buffer.close();
		System.out.println("Number of words is :" +words);
		System.out.println("Number of character is :" +character);
		System.out.println("Number of whiteSpace is :" +whitespace);
		

	}

}
