package testNGAssert;


import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_Assert {
	SoftAssert softAssert = new SoftAssert();
	@Test
	public void TC_01() {
		//1
		System.out.println("Step 1");
		String name = "Automation FC";
		//2
		System.out.println("Step 2");
		verifyEqual(name, "automation fc");
		//3
		System.out.println("Step 3");
		name = "Manual Testing";
		//4
		System.out.println("Step 4");
		verifyEqual(name, "Testing");
		
	}

	public boolean verifyEqual (Object actual, Object expected) {
		boolean pass = true;
		try {
			Assert.assertEquals(actual, expected);
		} catch (Throwable e) {
			pass = false;
		}
		return pass;
	}

	
}