package day44;

/*
 * 1) open app
 * 2) login app
 * 3) search
 * 4) advance search
 * 5) logout
 */

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods 
{
	
	@Test(priority = 1)
		void openapp()
	{
	    Assert.assertTrue(true);
	}

	@Test(priority = 2, dependsOnMethods = {"openapp"})
		void login() 
	{
	    Assert.assertTrue(false);
	}

	@Test(priority = 3, dependsOnMethods = {"login"})
	void search() 
	{
	    Assert.assertTrue(true);
	}

	@Test(priority = 4, dependsOnMethods = {"search", "login"})
	void advsearch() 
	{
	    Assert.assertTrue(true);
	}

	@Test(priority = 5, dependsOnMethods = {"advsearch"})
	void logout() 
	{
	    Assert.assertTrue(true);
	}
		

	}


