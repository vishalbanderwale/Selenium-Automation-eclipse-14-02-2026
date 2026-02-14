package handlers;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootstrapDropDown {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://jquery-az.com/boots/demo.php?ex=63.0_2");
			
			driver.manage().window().maximize();

	}

}
