package testNgAnnotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnoDemo4 {
	
	@BeforeSuite
	void beforeSuite() {
		System.out.println("before suite");
	}
	
	@AfterSuite
	void afterSuite() {
		System.out.println("after suite");
	}
	
	@BeforeTest
	void beforeTest() {
		System.out.println("before test");
	}
	
	@AfterTest
	void afterTest() {
		System.out.println("after test");
	}
	
	@BeforeClass
	void login() {
		System.out.println("before class");
		}
	
	@BeforeMethod
	void beforeMethod() {
		System.out.println("before method");
		}
	
	@AfterMethod
	void afterMethod() {
		System.out.println("after method");
		}
	
	@Test(priority=1)
	void search() {
		System.out.println("search method");
	}
	
	@Test(priority=2)
	void advSearch() {
		System.out.println("advsearch");
	}
	
@AfterClass
	void logout() {
		System.out.println("after class");
	}
	

}
