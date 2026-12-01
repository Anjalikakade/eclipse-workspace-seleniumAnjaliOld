package AllSalenium.PractiseSelenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleWindow {

	public static void main(String[] args)
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		//open new tab
		driver.switchTo().newWindow(WindowType.TAB);
		//get all windos tab
		Set<String> window =driver.getWindowHandles();
		Iterator<String> it =window.iterator();
		String Parent =it.next();
		String child =it.next();
		//switch to child window
		driver.switchTo().window(child);
		driver.get("https://rahulshettyacademy.com");
		String courceName=driver.findElement(By.xpath("//a[contains(text(),'Core java for Automation Testers')]")).getText();
		System.out.println(courceName);
		//swtich back to parent window
		driver.switchTo().window(Parent);
		driver.findElement(By.xpath("//input[@name ='name']")).sendKeys(courceName);
	
	}

}
