package uiTest;



	import java.time.Duration;
	import java.util.HashMap;
	import java.util.Map;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.*;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.Assert;
	import org.testng.AssertJUnit;
	import org.testng.annotations.AfterClass;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Listeners;
	import org.testng.annotations.Test;


	import base.BaseTest;
	import pageobjects.LoginPage;

	import utilities.ExcelUtil;
	@Listeners(listeners.TestListener.class)
	public class LaunchAppTestExcel extends BaseTest{
		
	 
		
		
		@Test (priority=0,enabled=true)
		public void launchappandvalidatetitle() {
			
			String actualpagetitle =driver.getTitle(); // return swag labs
			String expectedpagetitle= "Swag Labs";
			log.info("page title validated successfully");
			AssertJUnit.assertEquals(actualpagetitle, expectedpagetitle);
			AssertJUnit.assertTrue(page.isusernamedisplayed());
			AssertJUnit.assertTrue(page.ispassowrddisplayed());
			AssertJUnit.assertTrue(page.isloginbtndispalyed());
		}
		
		@Test(priority=1,enabled=true)
		public void invalidLoginTest() {
			String username =
	                ExcelUtil.getTestData("InvalidLogin", "Username");

	        String password =
	                ExcelUtil.getTestData("InvalidLogin", "Password");

	        String expectedError =
	                ExcelUtil.getTestData("InvalidLogin", "ExpectedResult");
			page.logintoapplication("wrong_user","wrong_pass");
			String error=page.geterrormessage();
			
	log.info("error message is displayed");
		AssertJUnit.assertTrue(error.contains("Username and password do not match"));
		}
		
		@Test(priority=2,enabled=true)
		public void emptyCredentialsTest() {
			driver.navigate().refresh();
			page.clickloginbtn();
		   // driver.findElement(By.id("login-button")).click();
		    String error = page.geterrormessage();
		    AssertJUnit.assertTrue(error.contains("Username is required"));
		}
		
		@Test(priority=3,enabled=true)
		public void lockedUserTest() {
		driver.navigate().refresh();	
		page.logintoapplication("locked_out_user", "secret_sauce");

		String error = page.geterrormessage();
		Assert.assertTrue(error.contains("locked out"));
		log.info("error message locked out is diplsyed successfully");
		}
		
		@Test (priority=4,enabled=true)
		public void logintoapp() {
			driver.navigate().refresh();
			page.logintoapplication("standard_user", "secret_sauce");

			String currentUrl = driver.getCurrentUrl();
			Assert.assertTrue(currentUrl.contains("inventory"));
			log.info("url contains inventory successfully");
		}
		
//		@Test(priority=5 ,enabled=true)
//		public void logoutTest() {
//			//page.logouttoapplication();
	//
//		    Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
//		log.info("url contains saucedemo successfully");
//		}
		
	

	
}
