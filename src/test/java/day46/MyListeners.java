package day46;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListeners implements ITestListener
{
	
	public void onStart(ITestContext context) 
	{
	   System.out.println("Test execution is started.......");
	  
	}
	public void onTestStart(ITestResult result)
	{
		System.out.println("On test start.......");
	 
	}
	public void onTestSuccess(ITestResult result) 
	{
		System.out.println("Test is successed.......");
	  
	}
	public void onTestFailure(ITestResult result) 
	{

		System.out.println("Test execution is Failed.......");
	 
	}
	public void onTestSkipped(ITestResult result) 
	{
		System.out.println("Test execution is skipped.......");   
		  
	}
	public void onFinish(ITestContext context) 
	{
		    
		System.out.println("Test execution is Finished.......");
	}

}
