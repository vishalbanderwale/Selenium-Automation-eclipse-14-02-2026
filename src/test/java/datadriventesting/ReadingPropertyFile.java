package datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;

import java.util.Set;

public class ReadingPropertyFile {

	public static void main(String[] args) throws IOException {
		
		
		//location of property file
		
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\ExcelData\\confi.properties");
		
		//loading property file
		
		Properties pr=new Properties();
		pr.load(file);
		
		//Reading data from property file
		
	String url=	pr.getProperty("appurl");
	String email=pr.getProperty("email");
	String password=pr.getProperty("password");
	String orderid=pr.getProperty("orderid");
	
	System.out.println(url+" "+email+" "+password+" "+orderid);
	
	//reading only keys
	
	//option-1
	
//Set<String>keys=pr.stringPropertyNames();
	
	//option-2
	
	Set<Object>keys=pr.keySet();
	
	System.out.println(keys);
	
	//reading all values from file
	
	Collection<Object>val=	pr.values();
	System.out.println(val);
	
	file.close();

				
	}

}
