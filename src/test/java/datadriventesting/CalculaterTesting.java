package datadriventesting;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CalculaterTesting {

	public static void main(String[] args) throws IOException {
		
WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html?classic=true");
			
			driver.manage().window().maximize();
			
			String filePath=System.getProperty("user.dir")+"\\ExcelData\\DrivenTesting.xlsx";
			
		int rows=Utility.getRowCount(filePath,"Sheet1");
		
		for(int r=1;r<=rows;r++) {
			
			//1)read the data from excel
			
			String prinical=Utility.getCellData(filePath,"Sheet1", r, 0);
		String interest=Utility.getCellData(filePath,"Sheet1", r, 1);
		String period=	Utility.getCellData(filePath,"Sheet1", r, 2);
		String fre=	Utility.getCellData(filePath,"Sheet1", r, 3);
		
	String expVal=	Utility.getCellData(filePath,"Sheet1", r, 4);
	
	//2)pass the data into application
	
	driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(prinical);
	
	driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(interest);
	
	driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(period);
	
	Select s=new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
		
		s.selectByIndex(2);
		
		Select s1=new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
		s1.selectByIndex(0);
		
		driver.findElement(By.xpath("//div[@class='cal_div']//a[1]")).click();
		
		//3)validation expected and actual value
		
	String actualValue=	driver.findElement(By.xpath("//span[@id='resp_matval']/strong")).getText();
	
	if(Double.parseDouble(expVal)==Double.parseDouble(actualValue)) {
		
		System.out.println("test case passed");
		Utility.setCellData(filePath, "Sheet1", r, 6, "pass");
		Utility.fillGreenColor(filePath, "Sheet1", r, 6);
		
	}else {
	
		System.out.println("test case failed");
		Utility.setCellData(filePath, "Sheet1", r, 6, "fail");
		Utility.fillRedColor(filePath, "Sheet1", r, 6);
		
		}
	
	driver.findElement(By.xpath("//div[@class='MT10']//a[2]")).click();
	
	
			

	}
		
		driver.quit();

}
	
}
