package uiAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class isEnabledTest {

	WebDriver driver;
	@BeforeClass
	public void browsersetup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/dynamic_controls");
	}
	
	@Test
	public void veriftfieldisenabledTest() {
//	WebElement inputbox=driver.findElement(By.xpath("//form[@id='input-example']/input"));
//	WebElement enablebtn=driver.findElement(By.xpath("//button[text()='Enable']"));
//	boolean enablebtnbeforeclick=inputbox.isEnabled();
//	System.out.println("before clicking the btn the state is"+enablebtnbeforeclick);
//	enablebtn.click();
//	
//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//   wait.until(ExpectedConditions.elementToBeClickable(inputbox));
//   
//   boolean enabledbtnafterclick = 	inputbox.isEnabled();
//  System.out.println("After clicking the btn the state is" +enabledbtnafterclick);
//  inputbox.sendKeys("ajayautomates");
		
		WebElement checkbox=driver.findElement(By.xpath("//div[@id='checkbox']"));
		boolean checkstatusbeforeclick=checkbox.isDisplayed();
		System.out.println("check status before click" + checkstatusbeforeclick);
		
		driver.findElement(By.xpath("//button[text()='Remove']")).click();
		
		boolean status =
				driver.findElements(By.xpath("//div[@id='checkbox']")).isEmpty();

				System.out.println(status);
}
	
	
//@AfterClass
//public void teardown()
//{
//	driver.quit();
//}	
	
	
}
