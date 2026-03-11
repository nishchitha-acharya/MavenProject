package com.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNgBasics {
    
	
	@BeforeTest
	public void launchChromeBrowser()
	{
		System.out.println("launching browser");
	}
	@BeforeClass
	public void urlEnter()
	{
		System.out.println("Entering url");
	}
	@BeforeMethod
	public void login()
	{
		System.out.println("sign up");
	}
	@Test
	public void homePageTest()
	{
		System.out.println("Home page");
	}
	@AfterMethod
	public void logout()
	{
		System.out.println("Logout");
	}
	@AfterClass
	public void closingBrowser()
	{
		System.out.println("close");
	}
	
}
