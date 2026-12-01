package AllSalenium.PractiseSelenium;

import static org.testng.Assert.assertEquals;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderSelectDate {

	public static void main(String[] args)
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\softtech\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		String month="6";
		String Date= "13";
		String year ="2028";
		String[] atualdate= {month,Date,year};
		driver.findElement(By.cssSelector(".react-date-picker__calendar-button__icon")).click(); //click on date symbol
		//click on year ->do one more click so it will open year
		driver.findElement(By.cssSelector(".react-calendar__navigation__label__labelText")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label__labelText")).click();
		//Select year
		driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
		//selectmonth
		driver.findElements(By.cssSelector(".react-calendar__year-view__months__month")).get(Integer.parseInt(month)-1).click();
		//click on date
		driver.findElement(By.xpath("//abbr[text()='"+Date+"']")).click();
		//check selected date and given date are same or not
		List<WebElement> dates=driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));
		
		for(int i=0;i<dates.size();i++)
		{
			System.out.println(dates.get(i).getAttribute("value"));
			assertEquals(dates.get(i).getAttribute("value"),atualdate[i]);
		}
		System.out.println("****");
	}

}
