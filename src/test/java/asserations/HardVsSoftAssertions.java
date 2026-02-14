package asserations;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {
	
//	@Test
//	void test_HardAssertion() {
//		
//		System.out.println("testing1...");
//		System.out.println("testing1...");
//		
//		Assert.assertEquals(1, 1); //pass how stat will be execute
//		Assert.assertEquals(1, 2); //failed below stat will not execute
//		
//		System.out.println("testing2...");
//		System.out.println("testing2...");
//		
//	}
	
	@Test
void test_SoftAssertion() {
		
		System.out.println("testing1...");
		System.out.println("testing1...");
		
		SoftAssert sa=new SoftAssert();
		
		// sa.assertEquals(1, 1); //pass how stat will be execute
		sa.assertEquals(1, 2); //failed below stat will not execute
		
		System.out.println("testing2...");
		System.out.println("testing2...");
		
		sa.assertAll(); //mandatory
		
	}

}
