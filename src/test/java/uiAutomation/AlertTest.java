package uiAutomation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AlertTest {

	WebDriver driver;
	@Test
	public void test() throws InterruptedException {
		
		driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		Thread.sleep(2000);
    Alert alert=driver.switchTo().alert();
	alert.accept();
	//alert.dismiss();
	
	}
	
}
