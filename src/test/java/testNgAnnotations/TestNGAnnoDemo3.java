package testNgAnnotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnoDemo3 {
	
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
