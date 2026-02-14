package testNgAnnotations;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

/*
 * 1)login
 * 2)search
 * 3)logout
 * 4)login
 * 5)adv search
 * 6)logout
 */

public class TestNGAnnotaions {
	
	

@BeforeMethod
	void login() {
		System.out.println("login");
		}
	
	@Test(priority=1)
	void search() {
		System.out.println("search method");
	}
	
	@Test(priority=2)
	void advSearch() {
		System.out.println("advsearch");
	}
	
	@AfterMethod
	void logout() {
		System.out.println("logout");
	}
	
	

}
