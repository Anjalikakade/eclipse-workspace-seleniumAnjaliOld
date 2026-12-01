package FileOperation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;

public class ReadTextFileFromURL {

	public static void main(String[] args) throws IOException 
	{
		String urlString = "https://public.karat.io/content/test/test_log.txt"; 
		
		URL urlink = new URL(urlString);
		BufferedReader buffer = new BufferedReader(new InputStreamReader(urlink.openStream()));
		
		String line;
		int total =0;
		while((line=buffer.readLine())!= null)
		{
			total +=OccurenceofString(line,"Block");
			
			//System.out.println(line);
		}
		buffer.close();
		System.out.println("Total Number of Occurence :" + total);

    }
	
	public static int OccurenceofString(String line,String Substring)
	{
		int count =0, index =0;
		while((index=line.indexOf(Substring, index))!=-1)
		{
			count++;
			index +=Substring.length();
		}
		
		return count;
	}
}
