package AllSalenium.PractiseSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowBasedPopUp {

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\softtech\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//driver.get("https://the-internet.herokuapp.com/");
		//1 .to handle the windows pop up pass the username and password in URL like below syntax
		//2. by using AutoIT tool as well we can handle the window based pop up
		//https://username:pass@url
		driver.get("https://admin:admin@the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Basic Auth")).click();
		 System.out.println(driver.findElement(By.xpath("//div[@id='content']//p")).getText());

	}

}
