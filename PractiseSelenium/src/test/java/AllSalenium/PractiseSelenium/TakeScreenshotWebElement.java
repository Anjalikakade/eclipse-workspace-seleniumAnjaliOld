package AllSalenium.PractiseSelenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TakeScreenshotWebElement {

	public static void main(String[] args) throws IOException 
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		WebElement name =driver.findElement(By.xpath("//input[@name ='name']"));
		name.sendKeys("Core java for Automation Testers");
		
		//take webelemnt screenshot
		File file =name.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("login.png"));
		
		
		//height and width of WebElemnt
		System.out.println("Height :"+ name.getRect().getDimension().getHeight());
		System.out.println("Height :" + name.getRect().getDimension().getWidth());
		driver.close();

	}

}
