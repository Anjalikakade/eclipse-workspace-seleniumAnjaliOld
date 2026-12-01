package AllSalenium.PractiseSelenium;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LinkAssignment 
{

	public static void main(String[] args)
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		
		//all links on page
		WebElement footer=driver.findElement(By.xpath("//div[@id='gf-BIG']"));
		System.out.println("Footer All links "+ footer.findElements(By.tagName("a")).size());
		
		//no of links available in first column in footer section
		
		 WebElement footerfirstcol=footer.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		 System.out.println("Links in Footer first colomn: "+footerfirstcol.findElements(By.tagName("a")).size());
		 
		 //click on all links available in first column
		 
		 for(int i =1;i<footerfirstcol.findElements(By.tagName("a")).size();i++)
		 {
			 String clickonlinktab = Keys.chord(Keys.CONTROL,Keys.ENTER);
			 footerfirstcol.findElements(By.tagName("a")).get(i).sendKeys(clickonlinktab);
		 }
		 
		 Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		while(it.hasNext())
		{
			 driver.switchTo().window(it.next());
			 System.out.println("Title:" + driver.getTitle());
		}
		driver.close();
		
	}

}
