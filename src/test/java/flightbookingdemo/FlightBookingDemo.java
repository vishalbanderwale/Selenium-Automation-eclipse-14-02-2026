package flightbookingdemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FlightBookingDemo {

	public static void main(String[] args) {
	
WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
			
			driver.manage().window().maximize();
			
			//Auto suggestion drop down
			
			driver.findElement(By.xpath("//input[@id='autosuggest']")).sendKeys("ind");
			
			List<WebElement>auto=driver.findElements(By.xpath("//ul[@id='ui-id-1']/li"));
			
	        System.out.println(auto.get(1).getText());	//India
	
            auto.get(1).click();
            
            
            //Dynamic Drop Down - from city 
            
            driver.findElement(By.xpath("//span[@id='ctl00_mainContent_ddl_originStation1_CTXTaction']")).click();
            
             //selecting city
            
            driver.findElement(By.xpath("//li/a[@text='Bhopal (BHO)']")).click();
            
            // selecting To city
            
            driver.findElement(By.xpath("(//li/a[@text='Hyderabad (HYD)'])[2]")).click();

            //selecting current date displayed on it
            
            driver.findElement(By.xpath("//a[@class='ui-state-default ui-state-active']")).click();
            
            // Return date disabled
            
            Boolean  r =driver.findElement(By.xpath("//input[@id='ctl00_mainContent_view_date2']")).isEnabled();
			
            System.out.println(r);
            
            //selecting the adult
            
            WebElement a=  driver.findElement(By.xpath("//div[@id='divpaxinfo']"));
            a.click();
            System.out.println(a.getText());
            
            //Incrementing the Adult 
            
//            for(int i=1;i<5;i++) {
//            	driver.findElement(By.xpath("//span[@id='hrefIncAdt']")).click();
//            }
//			
            int i=1;
            
          while(i<5) {
        		driver.findElement(By.xpath("//span[@id='hrefIncAdt']")).click();
        		i++;
          }
          
          //clicking on done
          
          driver.findElement(By.xpath("//input[@id='btnclosepaxoption']")).click();
          
          String  t1=   driver.findElement(By.xpath("//div[@id='divpaxinfo']")).getText();

          System.out.println(t1);
          
          //checkboxes
          
          driver.findElement(By.xpath("//input[@id='ctl00_mainContent_chk_friendsandfamily']")).click();
          
          //counting total checkboxes
          
          List<WebElement>c=driver.findElements(By.xpath("//div[@id='discount-checkbox']//input"));
          System.out.print(c.size());
          
          //static drop down-select options
          
          WebElement d= driver.findElement(By.xpath("//select[@id='ctl00_mainContent_DropDownListCurrency']"));
          
          d.click();
          
          Select d1=new Select(d);
          
          d1.selectByIndex(2);
          
          d.click();
          
          System.out.println(d1.getFirstSelectedOption().getText()); //5AED - 5 is hidden
          
          // Better to use this 
          
         // System.out.println(d1.getFirstSelectedOption().getDomAttribute("value"));
          
                              // OR
                               
          System.out.println(d1.getFirstSelectedOption().getAttribute("value"));
          
          // searching
          
          driver.findElement(By.xpath("//input[@id='ctl00_mainContent_btn_FindFlights']")).click();
          
	}

}
