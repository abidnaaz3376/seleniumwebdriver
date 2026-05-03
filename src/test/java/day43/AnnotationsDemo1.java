package day43;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/*
 * Test case 1
 * 1) Login to app
 * 2) Search
 * 3) Logout to app
 * 4) Login to app
 * 5) Adv Search
 * 6) Logout to app
 */

public class AnnotationsDemo1 
{
	@BeforeMethod()
	void login() 
	{
		System.out.println("This is login......");
	}
	@Test(priority=1)
	void search() 
	{
		System.out.println("This is search");
	}
	@Test(priority=2)
	void advancedsearch() 
	{
		System.out.println("This is advanced search");
	}
	@AfterMethod()
	void logout() 
	{
		System.out.println("This is logout");
	}

}
