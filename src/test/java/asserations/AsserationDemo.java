package asserations;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AsserationDemo {
	
	@Test
	void testTitle() {
		
		String expVal="helloworld";
		String actVal="hellowld";
		
//		if(expVal.equals(actVal)) {
//			System.out.println("passed");
	//	Assert.assertTrue(true);
//		}else {
//			System.out.println("failed");
	//	Assert.assertTrue(false);
//		}
		
		Assert.assertEquals(expVal,actVal);
		
	}

}
