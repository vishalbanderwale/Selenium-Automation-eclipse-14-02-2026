package testNgGrouping;

import org.testng.annotations.Test;

public class Grouping {
	
	@Test(priority=1,groups={"sanity"})
	void loginFacebook() {
		System.out.println("login facebook");
	}
	
	@Test(priority=2,groups={"sanity"})
	void loginEmail() {
		System.out.println("login email");
	}
	
	@Test(priority=3,groups={"sanity"})
	void logoutTwitter() {
		System.out.println("login twitter");
	}

}
