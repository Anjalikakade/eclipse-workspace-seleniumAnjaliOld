package ExcelDataDriven;

import java.io.IOException;
import java.util.List;

public class sampleTestCase {

	public static void main(String[] args) throws IOException 
	{
		//Create object of exceldata1 class to read excel value
		exceldata1 exl = new exceldata1();
		
		List l =exl.getData();
		System.out.println(l.get(0));
		System.out.println(l.get(1));
		System.out.println(l.get(2));
		System.out.println(l.get(3));
	}

}
