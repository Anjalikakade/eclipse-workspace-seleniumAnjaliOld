package AllSalenium.PractiseSelenium;

import org.openqa.selenium.*;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class BrokenLinks 
{

	public static void main(String[] args) throws MalformedURLException, IOException 
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\softtech\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		//take all list read each URL
		//by using java method form connection and find responce code
		/*List<WebElement> lists=driver.findElements(By.xpath("//table[@class='gf-t']//ul//li"));
		for(WebElement list:lists)
		{
			String eachurl = list.getAttribute("href");
			//By Using HTTPURLConnectionRequest method sent HTTP request and by using HEAD method check link is valid or not
			//HEAD mehod just check link is valid without loading all page : GET method will load page
			
			HttpURLConnection connection = (HttpURLConnection)new URL(eachurl).openConnection();
			connection.setRequestMethod("HEAD");
			connection.connect();
			int respCode =connection.getResponseCode();
			System.out.println(respCode);
			if(respCode>=400)
			{
				
			System.out.println("The link broken :" + eachurl + "with responce code:" + respCode);
			}
		}*/
		SoftAssert a= new SoftAssert();
		List<WebElement> lists = driver.findElements(By.xpath("//li[@class='gf-li']/a"));
		for(WebElement list:lists)
		{
			String url = list.getAttribute("href");
			//Open connect to call java method
			HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int reponceCode = conn.getResponseCode();
			System.out.println(reponceCode);
			a.assertTrue((reponceCode<400),"The link broken :" + url + "with responce code:" + reponceCode);
			/*if(reponceCode > 400)
			{
				System.out.println("The link broken :" + url + "with responce code:" + reponceCode);
				
				Assert.assertTrue(false);//Hard assertion used it fails the execution once match the condition and stop the execution
			}*/
			
		}
		a.assertAll();

	}

}
