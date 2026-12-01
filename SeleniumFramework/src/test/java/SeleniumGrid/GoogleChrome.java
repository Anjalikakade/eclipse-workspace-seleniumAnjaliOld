package SeleniumGrid;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class GoogleChrome 
{
	@Test
	public void Googlechrome() throws MalformedURLException
	{
		DesiredCapabilities cap = new DesiredCapabilities();
		cap.setBrowserName("chrome");
		WebDriver driver = new RemoteWebDriver(new URL("http://192.168.1.34:4444"),cap);
		
		driver.get("https://www.google.com/");
		driver.findElement(By.id("APjFqb")).sendKeys("rest api");
		System.out.println("Google");
		
		
	}

}
