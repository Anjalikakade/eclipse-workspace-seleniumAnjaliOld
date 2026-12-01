package AllSalenium.UploadExcelData;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;



import io.github.bonigarcia.wdm.WebDriverManager;
import net.bytebuddy.asm.MemberSubstitution.Substitution.Chain.Step.ForField.Write;

public class assignmentUploadDownloadExcelfile 
{
	@Test
	public void readModifyEExcelData() throws IOException
	{
		String fruitename="Apple";
		String filepath ="C:\\\\Users\\\\softtech\\\\Documents\\\\InputExcel.xlsx";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		// download the excel file
		driver.findElement(By.xpath("//button[@id='downloadButton']")).click();
		
		//Edit excel file 
		//1.get column number
		//get row number
		//update row no, column no with value
		
		int r=getRownumber(filepath,fruitename);
		int c=getColumnumber(filepath,"price");
		
		assertTrue(update(filepath,r,c,"450"));
		
		//upload excel file
		WebElement upload =driver.findElement(By.cssSelector("input[type='file']"));
		upload.sendKeys(filepath);
		
		//wait till msg successfully
		WebElement toastmsg = driver.findElement(By.xpath("//div[@class='Toastify__toast-body']/div[2]"));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(toastmsg)); // wait till appear
		String actualtext =toastmsg.getText();
		System.out.println(actualtext);
		assertEquals("Updated Excel Data Successfully.", actualtext);	
		wait.until(ExpectedConditions.invisibilityOf(toastmsg)); // wait till disaapear
		
		//compare actual value and updated value
		String PriceID= driver.findElement(By.xpath("//div[text()='Price']")).getAttribute("data-column-id");
		
		String PriceValue=driver.findElement(By.xpath("//div[text()='"+fruitename+ "']/parent::div/parent::div/div[@id='cell-"+ PriceID +"-undefined']")).getText();
		assertEquals("450", PriceValue);
		driver.close();
	}
	
	public int getRownumber(String file,String fruitename ) throws IOException
	{
		FileInputStream fis = new FileInputStream(file);
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheetname=book.getSheet("Input");
		Iterator<Row> rows=sheetname.rowIterator();
		int j=0;
		int rowAtual=0;
		while(rows.hasNext())
		{
			String data=null;
			Row firstrow=rows.next();
			Iterator<Cell> cell =firstrow.cellIterator();
			while(cell.hasNext())
			{
				Cell cellvalue =cell.next();
				if(cellvalue.getCellType()==CellType.STRING)
					data =cellvalue.getStringCellValue();
				else if(cellvalue.getCellType()==CellType.NUMERIC)
					data=String.valueOf(cellvalue.getNumericCellValue());
					
				if(data.equalsIgnoreCase(fruitename))
				{
					rowAtual=j; 
				}
			}
			j++;
		}
		System.out.println("RowNumber:" + rowAtual);
		
		return rowAtual;
	}
	public int getColumnumber(String file,String columnName ) throws IOException
	{
		int column=0;
		int k =0;
		FileInputStream fis = new FileInputStream(file);
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheetname=book.getSheet("Input");
		Iterator<Row> rows=sheetname.rowIterator();
		
			Row frow =rows.next();
			Iterator<Cell> Columncell=frow.cellIterator();
			while(Columncell.hasNext())
			{
				Cell value =Columncell.next();
				if((value.getStringCellValue()).equalsIgnoreCase(columnName))
				{
					column=k;
				}
				k++;
			}
		System.out.println("ColumnNo:"+ column);
		return column;
	}
	
	public boolean update(String file,int row,int col,String Value) throws IOException
	{
		FileInputStream fis = new FileInputStream(file);
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheetname=book.getSheet("Input");
		XSSFRow rowfiled=sheetname.getRow(row);		 // go to exactly row
		XSSFCell colField =rowfiled.getCell(col);
		colField.setCellValue(Value);
		// write need to create object of FileOutputstream 
		FileOutputStream fos = new FileOutputStream(file);
		book.write(fos);  // save excel
		fos.close();
		fis.close();
		return true;
		
	}
}
