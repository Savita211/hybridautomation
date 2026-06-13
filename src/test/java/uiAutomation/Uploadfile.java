package uiAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Uploadfile {

	WebDriver driver;
	@Test
	public void uploadfileTest() {
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		WebElement uploadfile=driver.findElement(By.id("file-upload"));
	
	uploadfile.sendKeys("\"C:\\Users\\shara\\Downloads\\image.jpg\"");
	WebElement clickupload=driver.findElement(By.id("file-submit"));
	clickupload.click();
	WebElement successmsg=driver.findElement(By.tagName("h3"));
	Assert.assertEquals(successmsg.getText(), "File Uploaded!");
	
	}
}
