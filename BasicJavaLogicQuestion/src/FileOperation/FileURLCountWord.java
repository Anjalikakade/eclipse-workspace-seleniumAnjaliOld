package FileOperation;

import java.io.*;
import java.net.*;
public class FileURLCountWord {

	public static void main(String[] args) 
	{
		String urlpath="https://example-files.online-convert.com/document/txt/example.txt";
		//Make connection to URL
		try 
		{
			URL  url =new URL(urlpath);
			BufferedReader buffer=new BufferedReader(new InputStreamReader(url.openStream()));
			String line;
			int totalword=0;
			while((line=buffer.readLine())!=null)
			{
				totalword +=findtotalword(line,"file");
			}
			buffer.close();
			System.out.println("Total word:" +totalword );
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}

	}
	public static int findtotalword(String line,String substring)
	{
		//abcghvabc
		int count=0,index=0;
		while((index=line.toLowerCase().indexOf(substring,index)) !=-1)
		{
			count++;
			index +=substring.length();
		}
		return count;
	}

}
