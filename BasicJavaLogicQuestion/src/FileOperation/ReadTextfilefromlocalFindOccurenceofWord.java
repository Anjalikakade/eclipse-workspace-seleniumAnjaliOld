package FileOperation;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadTextfilefromlocalFindOccurenceofWord 
{

	public static void main(String[] args) throws IOException 
	{
		String filepath ="C:\\Users\\softtech\\Documents\\Input.txt";
		BufferedReader buffer = new BufferedReader(new FileReader(filepath));
		String line;
		int count =0;
		while((line=buffer.readLine())!=null)
		{
			count +=OccurrenceofWord(line,"pune");
			//System.out.println(line);
		}
		buffer.close();
		System.out.println("Total Number of Occurence :" + count);

	}
	public static int OccurrenceofWord(String line,String substring)
	{
		int count=0,index=0;
		//abcabcabc
		//abc
		while((index=line.indexOf(substring, index))!=-1)
		{
			count ++;
			index +=substring.length();
		}
		return count;
	}

}

