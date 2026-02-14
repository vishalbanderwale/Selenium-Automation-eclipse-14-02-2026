package asserations;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAsserations {

	@Test
void test() {
	
	//Assert.assertEquals(false, false); //passed
	//	Assert.assertEquals("123", 123); //failed
	//	Assert.assertEquals("hi", "hi"); //passed
	//	Assert.assertEquals("123", "hi"); //failed
		
	//	Assert.assertNotEquals(false, true); //passed
	//	Assert.assertNotEquals("123", "123"); //failed
		
	//	Assert.assertTrue(true); //passed
	//	Assert.assertTrue(false); //failed
		
	//	Assert.assertTrue(1==2); //failed
		
	//	Assert.assertFalse(false); //passed
	//	Assert.assertFalse(true); //failed
		
		Assert.fail();
	
}

}
