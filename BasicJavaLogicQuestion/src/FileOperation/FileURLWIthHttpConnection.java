package FileOperation;

import java.net.*;
import java.io.*;

public class FileURLWIthHttpConnection {

	public static void main(String[] args) 
	{
		String filepath="https://example-files.online-convert.com/document/txt/example.txt";
		
		try 
		{
			URL url= new URL(filepath);
			//make connection 
			HttpURLConnection conn = (HttpURLConnection)url.openConnection();
			conn.setRequestMethod("GET");
			//check responce code
			int t=0;
			if(conn.getResponseCode()==HttpURLConnection.HTTP_OK)
			{
				
				BufferedReader buffer = new BufferedReader(new InputStreamReader(conn.getInputStream()));
				String line;
				while((line=buffer.readLine()) !=null)
				{
					t +=findw(line,"file");
				}
			}
			System.out.println("Total word:"+ t);
			
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}

	}
	public static int findw(String line,String sub)
	{
		int count=0,index=0;
		while((index=line.indexOf(sub,index))!=-1)
		{
			count++;
			index +=sub.length();
		}
		return count;
	}

}
