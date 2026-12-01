package AllSalenium.PractiseSelenium;
import org.openqa.selenium.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CountTotalNoOfCheckBox {

	public static void main(String[] args)
	{

       
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\softtech\\chromedriver-win64\\chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 driver.manage().window().maximize();
		 WebElement checkbox = driver.findElement(By.id("checkBoxOption1"));
		 WebElement checkbox2 = driver.findElement(By.id("checkBoxOption2"));
		 //click on first checkbox
		 checkbox.click();
		 checkbox2.click();
		 if(checkbox.isSelected())
		 {
			 System.out.println("Checkbox 1 is selected");
		 }
		 //uncheck it again and verify it uncheked successfully
		 checkbox2.click();
		 if(!checkbox2.isSelected())
		 {
			 System.out.println("Checkbox 2 is Not selected");
		 }
		
		 //count no of checkbox in web page
		  System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
		  driver.close();
		  
	}

}
