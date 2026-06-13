package uiAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class scrolltobottomofpage {
	WebDriver driver;
	
	
	
	@Test
	public void scrollintoviewTest() throws InterruptedException {	
		driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/documentation/webdriver/");	
		JavascriptExecutor jse= (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0,document.body.scrollHeight);");
		//0 => scroll horizontally
		//document.body.scrollHeight -> scroll vertically down to the bottom page
		Thread.sleep(5000);
		driver.quit();
}
}