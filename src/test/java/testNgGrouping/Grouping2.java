package testNgGrouping;

import org.testng.annotations.Test;

public class Grouping2 {
	
	@Test(priority=1,groups={"regression"})
	void signUpFacebook() {
		System.out.println("signup facebook");
	}
	
	@Test(priority=2,groups={"regression"})
	void signUpEmail() {
		System.out.println("signup email");
	}
	
	@Test(priority=3,groups={"regression"})
	void signUpTwitter() {
		System.out.println("signup twitter");
	}

}
