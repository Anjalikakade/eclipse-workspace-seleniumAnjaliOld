package AllSalenium.PractiseSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownExample {

	public static void main(String[] args) 
	{

		//WebDriverManager.chromedriver().setup();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\softtech\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		Select dropdown = new Select(driver.findElement(By.xpath("//select[@id ='dropdown-class-example']")));
		dropdown.selectByVisibleText("Option2");
		dropdown.selectByValue("option3");
		dropdown.selectByIndex(1);
		System.out.println(driver.findElement(By.xpath("//select[@id ='dropdown-class-example']")).isSelected());
		}

}
