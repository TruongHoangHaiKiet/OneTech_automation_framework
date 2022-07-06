package testNGAssert;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Hard_Assert {
	@Test
	public void TC_01() {
		//1
		String name = "Automation FC";
		//2
		Assert.assertEquals(name, "automation fc");
		//3
		System.out.println(name);
		//4
		name = "Manual Testing";
		//5
		System.out.println(name);
		
	}

	

	
}