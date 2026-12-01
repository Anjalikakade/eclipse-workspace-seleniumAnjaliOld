package AllSalenium.PractiseSelenium;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouceKeyBoardAction {

	public static void main(String[] args) 
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		Actions a = new Actions(driver);
		
		//1. doubleclick on element 
		WebElement element=driver.findElement(By.xpath("//table[@id='product']/tbody/tr/th[1]"));
		JavascriptExecutor js = (JavascriptExecutor)driver ;
		js.executeScript("window.scrollBy(0,500)");
		a.doubleClick(element);
		a.contextClick(element);
		a.moveToElement(element);
		
		System.out.println("URL:" +driver.getCurrentUrl());
		System.out.println("Title:" + driver.getTitle());
		System.out.println("PageSource:"+ driver.getPageSource()); /// print the HTML code
		
		
			
		

	}

}
