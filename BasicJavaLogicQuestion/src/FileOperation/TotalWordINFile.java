package FileOperation;
import java.io.*;

public class TotalWordINFile {

	public static void main(String[] args) throws IOException 
	{
		String filepath ="C:\\Users\\softtech\\Documents\\Input.txt";
		try(BufferedReader buffer = new BufferedReader(new FileReader(filepath)))
		{
	
		String line;
		int words=0;
		int character =0;
		int whitespace =0;
		int count=0;
		while((line=buffer.readLine())!=null)
		{
			character +=line.length();
			String[] array=line.split(" ");
			words +=array.length;
			whitespace =words-1;
			count +=findTotalWord(line,"pune");
			
		}
		// write text into file
		String f ="C:\\Users\\softtech\\Documents\\AddNewText.txt";
		BufferedWriter b= new BufferedWriter(new FileWriter(f));
		b.write("Hii");
		b.close();
		buffer.close();
		System.out.println("Total word:"+ words);
		System.out.println("Total character:"+ character);
		System.out.println("Total whitespace:"+ whitespace);
		System.out.println("Pune is available no of times:"+ count);
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
 
	}
	public static int findTotalWord(String line,String sub)
	{
		int count=0,index=0;
		while((index=line.toLowerCase().indexOf(sub,index))!=-1)
		{
			count++;
			index =index + sub.length();
		}
		return count;
	}

}
