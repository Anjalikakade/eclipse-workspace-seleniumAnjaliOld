package AllSalenium.PractiseSelenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnterTextandClickLastLinkonWebpage 
{

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\softtech\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		WebElement searchbox=driver.findElement(By.id("APjFqb"));
		searchbox.sendKeys("movies theater");
		searchbox.sendKeys(Keys.RETURN);
		List<WebElement> links=driver.findElements(By.tagName("a"));
		if(links.size()>0)
		{
			WebElement lastlink = links.get(links.size()-1);
			
			System.out.println("Clicked on: " + lastlink.getAttribute("href"));
			lastlink.click();
		}

	}

}
