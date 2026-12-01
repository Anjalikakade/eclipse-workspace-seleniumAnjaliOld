package AllSalenium.PractiseSelenium;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignmentWait {

	public static void main(String[] args) 
	{
		String[] deviceList= {"iphone X","Samsung Note 8","Nokia Edge","Blackberry"};
		int j =0;
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\softtech\\chromedriver-win64\\chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/loginpagePractise/#/");
		 driver.manage().window().maximize();
		 driver.findElement(By.cssSelector("input[id='username']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("input[id='password']")).sendKeys("learning");
		driver.findElement(By.xpath("//input[@value='user']")).click();
		//handle alert expicit wait
		WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(10));
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='okayBtn']")));
		driver.findElement(By.xpath("//button[@id='okayBtn']")).click();
		WebElement selectinput = driver .findElement(By.xpath("//select[@class='form-control']"));
		Select dropdown = new Select(selectinput);
		//dropdown.selectByValue("Consultant");
		dropdown.selectByIndex(2);
		
		driver.findElement(By.xpath("//input[@id='terms']")).click();
		driver.findElement(By.xpath("//input[@id='signInBtn']")).click();
		
		System.out.println("Sign In....");
		
		System.out.println("Sign In....");
		List<WebElement> devices= driver.findElements(By.xpath("//h4[@class='card-title']"));
		for(int i =0;i<devices.size();i++)
		{
			String deviceName = devices.get(i).getText();
			List al =Arrays.asList(deviceList);
			if(al.contains(deviceName))
			{
				driver.findElements(By.xpath("//button[@class='btn btn-info']")).get(i).click();
				System.out.println("Device Added:"+ deviceName);
				if(j==deviceList.length)
				{
					break;
				}
			}
			
		}
		driver.findElement(By.xpath("//a[@class='nav-link btn btn-primary']")).click();
	}

}
