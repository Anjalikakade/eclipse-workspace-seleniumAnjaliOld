package ExcelDataDriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class excelData {

	public static void main(String[] args) throws IOException 
	{
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Dhananjay Sarak\\OneDrive\\Desktop\\Anjali S\\Input.xlsx");
		XSSFWorkbook workbook =new XSSFWorkbook(fis);
		int sheet = workbook.getNumberOfSheets();
		System.out.println(sheet);
		for(int i=0;i<sheet;i++)
		{
			if(workbook.getSheetName(i).equalsIgnoreCase("testcase"))
			{
				XSSFSheet sheetname =workbook.getSheetAt(i);
				
				Iterator<Row> rows =sheetname.iterator();
				Row firstrow =rows.next();   // need to find column for test case id so find fist row
				
				Iterator<Cell> cells = firstrow.cellIterator();
				int k=0,column=0;
				while(cells.hasNext())
				{
					Cell cel=cells.next();
					if(cel.getStringCellValue().equalsIgnoreCase("testcaseID"))
					{
						column =k;
					}
					k++;
				}
				System.out.println("Column:" + column);
				
				//Now got the testId column from that print all row value of testcaseid purchase
				while(rows.hasNext())
				{
					Row row =rows.next();
					if(row.getCell(column).getStringCellValue().equalsIgnoreCase("Order"))
					{
						 Iterator<Cell> c=row.cellIterator();
						 while(c.hasNext())
						 {
							 String cval=c.next().getStringCellValue();
							 System.out.println(cval);
						 }
					}
				}
				
			}
		}

	}

}
