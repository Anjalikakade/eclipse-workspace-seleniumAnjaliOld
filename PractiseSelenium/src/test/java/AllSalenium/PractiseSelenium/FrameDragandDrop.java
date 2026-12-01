package AllSalenium.PractiseSelenium;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FrameDragandDrop {

	public static void main(String[] args)
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/droppable/");
		//print no of frames available in page
		
		System.out.println("No of Frames:" +driver.findElements(By.tagName("iframe")).size());
		
		//switch to frame
		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class='demo-frame']")));
		
		WebElement source =driver.findElement(By.cssSelector("div[id='draggable']"));
		WebElement target =driver.findElement(By.cssSelector("div[id='droppable']"));
		Actions action = new Actions(driver);
		action.dragAndDrop(source, target).build().perform(); // drag and drop 

	}

}
