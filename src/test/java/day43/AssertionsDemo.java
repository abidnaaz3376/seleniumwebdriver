package day43;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo 
{
	@Test
	void assertiondemo() 
	{
		String act_title="Openshop";
		String exp_title="OpenCart";
		
		/*if(act_title.equals(exp_title)) 
		{
			System.out.println("Test Passed");
		}
		else 
		{
			System.out.println("Test Failed");
		}*/
		
		//Assert.assertEquals(act_title, exp_title);
		
		if(act_title.equals(exp_title)) 
		{
			System.out.println("Test Passed");
			Assert.assertTrue(true);
		}
		else 
		{
			System.out.println("Test Failed");
			Assert.assertTrue(false);
		}
	}
}
