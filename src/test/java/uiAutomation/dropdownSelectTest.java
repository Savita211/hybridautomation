package uiAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class dropdownSelectTest {

	WebDriver driver;
	
	@Test
	public void dropdownvalidation() {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/dropdown");
		WebElement dropdownselect=driver.findElement(By.id("dropdown"));
		
		Select dropdown=new Select(dropdownselect);
		//passing the webelement to select class, so that selenium perform dropdown related action
//		//select dropdown based on value
//		dropdown.selectByValue("2");
//		
//		//select dropdown based on visible text
//				dropdown.selectByVisibleText("option 2");
//				
				//select dropdown based index
				dropdown.selectByIndex(1);
	}
}
