package AllSalenium.PractiseSelenium;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinksAssignment {

	public static void main(String[] args)
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\softtech\\chromedriver-win64\\chromedriver.exe");
		
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://www.qaclickacademy.com/practice.php");
			driver.manage().window().maximize();
			// 1:count total number of links available on webpage
			System.out.println("Total Links Available on Page : "+ driver.findElements(By.tagName("a")).size());
			 //2count total no of links available in footer section
			 //step 1.move minidriver contral into footer section currently drive have contral on full page 
			 //step 2.then use size() method to count
			WebElement fotterdriver =driver.findElement(By.xpath("//div[@id='gf-BIG']"));
			System.out.println("Total Links Available in Fotter: "+ fotterdriver.findElements(By.tagName("a")).size());
			
			//3.cpunt no of links available in first column of footer section
			  //step1:limit the scope to coumn of footer from the above minidriver(fotterdriver)
			 WebElement firstColumnfooter = fotterdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
			 List<WebElement> FClist =firstColumnfooter.findElements(By.tagName("a"));
			 System.out.println("Links on fotter first column:" + FClist.size());
			 
			 //4.click on each link in available in first column o footer section
			 for(int i=0;i<FClist.size();i++)
			 {
				 WebElement eachlist=FClist.get(i);
				 eachlist.sendKeys(Keys.CONTROL,Keys.ENTER);
			 }
			 
			Set<String> windows= driver.getWindowHandles();
			Iterator<String> it=windows.iterator();
			while(it.hasNext())
			{
				String value =it.next();
				System.out.println(driver.switchTo().window(value).getTitle());
			}
					
	}

}
