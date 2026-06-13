package TestNG;

import org.testng.annotations.Test;

public class grouping {

	@Test(enabled=true,groups={"smoke"})
	public void login1() {
		System.out.println("i am smoke group");
	}
	
	@Test(enabled=true,groups={"regression"})
	public void login2() {
		System.out.println("i am regression group");
	}
	
	@Test(enabled=true,groups={"smoke","regresssion"})
	public void login3() {
		System.out.println("i am part of regression group");
	}
}
