package AllSalenium.PractiseSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HTMLSSLCertificate {

	public static void main(String[] args) 
	{
		//chromeoptions class will help you to manage behavior of the chrome
		ChromeOptions option = new ChromeOptions();
		option.setAcceptInsecureCerts(true);
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.get("https://expired.badssl.com");
		System.out.println("Title : "+driver.getTitle());
	}

}
