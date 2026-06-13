package TestNG;

import org.testng.annotations.Test;

public class invocationCountTest {

	@Test(invocationCount=5)
	public void testmethod() {
		System.out.println("i will be executed 5 times");
	}
}
