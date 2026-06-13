package TestNG;

import org.testng.annotations.Test;

public class dependsOnMethodsTest {

	@Test
	public void login() {
		System.out.println("logged in successfully");
	}
	
	@Test(dependsOnMethods="login")
	public void dashboard() {
		System.out.println("i will be executed only if test is passed");
	}
}
