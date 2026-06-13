package uiAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseOverTest {

	WebDriver driver;
	public void mouseoverusingaction() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/hovers/");
		WebElement imageelement = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
		WebElement profilelink = driver.findElement(By.xpath("(//a[contains(text(),'View profile')])[1]"));		
		Actions actions = new Actions(driver);
		actions.moveToElement(imageelement).perform();
		Thread.sleep(5000);
		profilelink.click();
		Thread.sleep(5000);
		driver.quit();
	}
}
