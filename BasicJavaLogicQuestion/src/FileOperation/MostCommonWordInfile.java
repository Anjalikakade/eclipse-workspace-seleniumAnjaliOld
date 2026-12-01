package FileOperation;
import java.io.*;
import java.util.*;

public class MostCommonWordInfile {

	public static void main(String[] args) 
	{
	
		String file="C:\\Users\\softtech\\Documents\\Input.txt";
		MostWord result=findword(file);
		if(result !=null)
		{
			System.out.println("Max word:" + result.getWord()+" " + result.getCount());
		}
		else
			System.out.println("No word return");
	}
		
	public static MostWord findword(String file)
	{

		Map<String,Integer>map = new HashMap<String,Integer>();
		int max=0;
		String mword=null;
		try
		{
			BufferedReader b = new BufferedReader(new FileReader(file));
			String line;
			while((line=b.readLine())!=null)
			{
				String[] words=line.toLowerCase().split("\\W+");
				for(String word: words)
				{
				
					map.put(word, map.getOrDefault(word,0)+1);
				}
					
				
				
			}
			
			// iterate map
			for(Map.Entry<String,Integer> entry:map.entrySet())
			{
				
				if(entry.getValue()>max)
				{
					mword=entry.getKey();
					max=entry.getValue();
				}
				
			}
					
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	
		return mword !=null ? new MostWord(mword,max):null;
	}

}
