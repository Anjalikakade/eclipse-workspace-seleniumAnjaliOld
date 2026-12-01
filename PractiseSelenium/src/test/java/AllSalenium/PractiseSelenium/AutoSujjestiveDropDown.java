package AllSalenium.PractiseSelenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoSujjestiveDropDown 
{

	public static void main(String[] args) throws InterruptedException 
	{
		String name ="Anjali";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.cssSelector("input[id='autosuggest']")).sendKeys("ind");
		Thread.sleep(1000);
		
		List<WebElement> DropDownList = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		
		for(WebElement w:DropDownList)
		{
			if(w.getText().equalsIgnoreCase("India"))
			{
				w.click();
				break;
			}
		}
	}

}
