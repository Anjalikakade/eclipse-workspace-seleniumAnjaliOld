package SeleniumGrid;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Edge 
{
	@Test
	public void getTitle() throws MalformedURLException
	{
		DesiredCapabilities cap = new DesiredCapabilities();
		cap.setCapability(CapabilityType.BROWSER_NAME, "edge");
		WebDriver driver = new RemoteWebDriver(new URL("http://192.168.1.34:4444"),cap);
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		
		System.out.println(driver.getTitle());
	}

}
