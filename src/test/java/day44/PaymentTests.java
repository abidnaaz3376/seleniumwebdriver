package day44;

import org.testng.annotations.Test;

public class PaymentTests 
{
	@Test(priority=1, groups= {"sanity","regression", "functional"})
	void paymentinrupee() 
	{
		System.out.println("This is payment in by rupee....");
	}
	@Test(priority=2, groups= {"sanity","regression","functional"})
	void paymentindollars() 
	{
		System.out.println("This is payment in dollars....");
	}
	

}
