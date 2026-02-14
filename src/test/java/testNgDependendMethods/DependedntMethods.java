package testNgDependendMethods;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependedntMethods {
	
	@Test(priority=1)
	void openapp() {
		
		Assert.assertTrue(false);
	}

	@Test(priority=2,dependsOnMethods={"openapp"})
	void login() {
		System.out.println("hi");
		Assert.assertTrue(false);
	}
	
	@Test(priority=3)
	void search() {
		Assert.assertTrue(false);
	}
	
	@Test(priority=4,dependsOnMethods={"openapp","search"})
	void advSearch() {
		
	}
	
	@Test(priority=5)
	void logout() {
		
	}
}
