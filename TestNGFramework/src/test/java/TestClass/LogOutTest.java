package TestClass;

import org.testng.annotations.Test;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;

import PageClass.LogOutPage;
import PageClass.LoginPage;
import Utilities.BaseClass;
import Utilities.ListenersImplementation;



@Listeners(ListenersImplementation.class)
public class LogOutTest extends BaseClass {
	
	@Test(groups="sanity")
	public static void logOutButton() throws IOException, InterruptedException
	{
	    LoginTest.executeLogin();
	    
	   
	    driver.findElement(LoginPage.hamburgerMenu()).click();
	    driver.findElement(LoginPage.hamburgerMenu()).click();
	    driver.findElement(LogOutPage.LogOutBtn()).click();
	    
	    
	}
	

}
