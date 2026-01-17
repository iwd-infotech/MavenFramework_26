package test;

import org.testng.annotations.Test;

import core.StepBaseClass;
import pages.LoginPage;

public class TestRunClass extends StepBaseClass{
	LoginPage objLoginPage;
	
	@Test (priority = 1)
	public void browserLaunch() {
		setup();
		System.out.println("Browser has launched");
		
	}
	
	@Test (priority = 2)
	public void loginTestCase() {
		objLoginPage = new LoginPage();
		System.out.println("Login successfully");
	}
	
	@Test (priority = 3)
	public void tearDown() {
		close();
		System.out.println("Closed all the browser");
	}

}
