package FileOperation;
import java.net.*;
import java.io.*;

public class PURLCountWord {

	public static void main(String[] args) 
	{
		try 
		{
			URI uri = new URI("https://example-files.online-convert.com/document/txt/example.txt");
			URL url= uri.toURL();
			BufferedReader b = new BufferedReader(new InputStreamReader(url.openStream()));
			String line;
			int total=0;
			while((line=b.readLine())!=null)
			{
				total += findword(line,"file");
			}
			System.out.println("Words: " + total);
			
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}

	}
	
	public static int findword(String str,String sub)
	{
		
		int count=0,index=0;
		while((index= str.toLowerCase().indexOf(sub,index))!=-1)
		{
			count++;
			index += str.length();
		}
		
		return count;
	}

}
