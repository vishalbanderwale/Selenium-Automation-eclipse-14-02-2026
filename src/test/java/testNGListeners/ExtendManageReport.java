package testNGListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

//  ExtendManageReport is a Listener class
// we are creating a utility file 



public class ExtendManageReport implements ITestListener {
	
	public ExtentSparkReporter sparkReporter; // UI of the report
	
	public ExtentReports extent;// populate common info on the report
	
	public ExtentTest test; // creating entries and updating results on reports
	
	 public void onStart(ITestContext context) {
		 
		 sparkReporter=new ExtentSparkReporter(System.getProperty("user.dir")+"/Reports/Generate.html");
		  
		 sparkReporter.config().setDocumentTitle("Automation Report");
		 sparkReporter.config().setReportName("demo1");
		 sparkReporter.config().setTheme(Theme.STANDARD);
		 
		 extent=new ExtentReports();
		 extent.attachReporter(sparkReporter);
		 
	extent.setSystemInfo("computer name", "local host");
	extent.setSystemInfo("browser", "chrome");
	extent.setSystemInfo("tester", "vishal");
	extent.setSystemInfo("os", "windows");
		  }

	 public void onTestSuccess(ITestResult result) {
		 
		 // result variable will hold all info test passed
		 
		test=extent.createTest(result.getName()); // creating new entry in report
		test.log(Status.PASS,"test case passed is :"+result.getName()); // update status:pass/fail/skip
		  
		  }
	 
	 public void onTestFailure(ITestResult result) {
		 
		test= extent.createTest(result.getName());
		test.log(Status.FAIL, "test case failed is :"+result.getName());
		 test.log(Status.FAIL, "test case failed cause:"+result.getThrowable());
		  
		  }
	 
	public  void onTestSkipped(ITestResult result) {
		    
		test=extent.createTest(result.getName());
		test.log(Status.SKIP, "test case is skipped"+result.getName());
		  }
	 
	
	 
	 public void onFinish(ITestContext context) {
		 extent.flush();
		  
		  }

}
