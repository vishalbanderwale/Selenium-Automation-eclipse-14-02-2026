package testNgdemo;

import org.testng.annotations.Test;

/*
 1)open appliction
 2)login to application
 3)logout of application
 */
public class TestNGDemo {
	
	@Test(priority=1)
	 void openApp() {
		 
		 System.out.println("open the application");
		
	}
	 
	@Test(priority=2)
	 void loginApp() {
		 System.out.println("login the application");
		 
	 }
	 
	@Test(priority=3)
	 void logoutApp() {
		 System.out.println("logout of application");
	 }
	
	

}
