package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	WebDriver driver;
	
	By username=By.id("user-name");
	By password=By.id("password");
	By loginbutton=By.id("login-button");
	By errormessage=By.cssSelector("[data-test='error']");
	By menubutton=By.id("react-burger-menu-btn");
	By logoutbutton = By.id("logout_sidebar_link");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void enterusername(String user) {
		driver.findElement(username).sendKeys(user);
	}
	
	public void enterpassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}
	public void clickloginbtn() {
		driver.findElement(loginbutton).click();
	}
	public void logintoapplication(String user,String pwd) {
		enterusername(user);
		enterpassword(pwd);
		clickloginbtn();
	}
	public void logouttoapplication() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  
    // Step 1: Click menu button
    driver.findElement(By.id("react-burger-menu-btn")).click();

//	    // Step 2: Wait until logout is visible
//Step 2: Wait until logout is visible
 wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link")));
//
//	   // Step 3: Click logout
   driver.findElement(By.id("logout_sidebar_link")).click();
//
//	    // Step 4: Validate
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
		
	}
	
	public String geterrormessage() {
		return driver.findElement(errormessage).getText();
	}
	public boolean isusernamedisplayed() {
		return driver.findElement(username).isDisplayed();
	}
	public boolean ispassowrddisplayed() {
		return driver.findElement(password).isDisplayed();
	}
	public boolean isloginbtndispalyed() {
		return driver.findElement(loginbutton).isDisplayed();
	}
	
}
