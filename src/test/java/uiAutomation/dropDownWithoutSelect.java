package uiAutomation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class dropDownWithoutSelect {

	
	WebDriver driver;
	@Test
	public void dropdownvalidation() {
		driver=new ChromeDriver();
		driver.get("https://www.spicejet.com/");
		WebElement opendropdown=driver.findElement(By.xpath("//div[text()='INR']"));
	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(opendropdown));
	opendropdown.click();
		
	//iterationg list from 0 to nth value hardcoded the value we have to select
	List<WebElement> dropdownlist=driver.findElements(By.xpath("//div[contains(@class,'css-76zvg2')]"));
	for(int i=0;i<dropdownlist.size();i++) {
		String value =dropdownlist.get(i).getText();
		System.out.println(value);
		if(value.equals("USD")) {
			dropdownlist.get(i).click();
			System.out.println("USD selected successfully");
			break;
		}
	}
	}
}
