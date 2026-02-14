package testNGListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {
	
	 public void onStart(ITestContext context) {
		    System.out.println("execute first");
		  }
	
public void onTestStart(ITestResult result) {
		   System.out.println("execute before every test start");
		  }

	 public void onTestSuccess(ITestResult result) {
		    System.out.println("execute on test success");
		  }
	 
	 public void onTestFailure(ITestResult result) {
		  System.out.println("execute on test failure");
		  }
	 
	 public void onTestSkipped(ITestResult result) {
		   System.out.println("execute on test skip");
		  }

}
