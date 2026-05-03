package day43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions 

{
	@Test
	void test() 
	{
		//Assert.assertEquals("xyz", "xyz"); //passed
		//Assert.assertEquals("123", "xyz");  //failed
		//Assert.assertEquals("xyz", "345");  //failed
		//Assert.assertEquals(123, 456); //failed
		
		//Assert.assertNotEquals("xyz", "xyz"); //failed
		//Assert.assertNotEquals("xyz", 123);  //Passed
		
		//Assert.assertTrue(true);  //pass
		//Assert.assertTrue(false); //fail
		
		//Assert.assertTrue(1==2); //fail
		//Assert.assertTrue(1==1); //pass
		
		//Assert.assertFalse(1==2); //pass
		//Assert.assertFalse(1==1); //fail
		
		//Assert.fail();
		
	}

}
