

package ExcelDataDriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class exceldata1 {

	public List getData() throws IOException 
	{
		//Create workBook object 
		FileInputStream fis = new FileInputStream("C:\\Users\\Dhananjay Sarak\\OneDrive\\Desktop\\Anjali S\\Input.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		//get sheet count and the sheet name
		List a= new ArrayList<>();
		int sheet = workbook.getNumberOfSheets();
		System.out.println(sheet);
		for(int i=0;i<sheet;i++)
		{
			if(workbook.getSheetName(i).equalsIgnoreCase("testcase"))
			{
				XSSFSheet sheetA = workbook.getSheetAt(i); // find exact sheet
				//for row
				Iterator<Row> rows=	sheetA.iterator();
				Row firstrow =rows.next();   // read first row and then find Column testcaseid 
				int k=0,column=0;
				Iterator<Cell> cells=firstrow.cellIterator();
				while(cells.hasNext())
				{
					Cell cel=cells.next();
					if(cel.getStringCellValue().equalsIgnoreCase("testcaseID"))
					{
						column =k;
					}
					k++;
				}
				
				System.out.println(column);
				//now we have column for test case id 
				//read the data for test case id order 
				//store in one ArrayList
				
				while(rows.hasNext())
				{
					Row r=rows.next();
					if(r.getCell(column).getStringCellValue().equalsIgnoreCase("Order")) //check for test case id
					{
						Iterator<Cell> cell =r.cellIterator(); // read all row value for Order test case(ie.all cells)
						while(cell.hasNext())
						{
							a.add(cell.next().getStringCellValue());
						}
					}
				}
			}
		}
		return a;
		
	}

}
