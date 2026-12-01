package FileOperation;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WritiTextINtoTextFile {

	public static void main(String[] args) throws IOException
	{
		String filepath ="C:\\Users\\softtech\\Documents\\AddNewText.txt";
		String addText="Hiiiii";
		//open file
		FileWriter f=new FileWriter(filepath);
		BufferedWriter b = new BufferedWriter(f);
		b.write(addText);
		b.close(); 
		// it just add new text remove all available text 

	}

}
