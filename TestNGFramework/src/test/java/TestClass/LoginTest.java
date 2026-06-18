package TestClass;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClass.LoginPage;
import Utilities.BaseClass;
import Utilities.FetchDataFromExcel;
import Utilities.ListenersImplementation;


@Listeners(ListenersImplementation.class)
public class LoginTest extends BaseClass {
	
	
	@Test(priority=0,groups="sanity",retryAnalyzer=Utilities.RetryAnalyzer.class,timeOut=20000)
	public static void executeLogin() throws IOException, InterruptedException
	{
		
		driver.findElement(LoginPage.hamburgerMenu()).click();
		driver.findElement(LoginPage.loginBtn()).click();
		driver.findElement(LoginPage.userName()).sendKeys(FetchDataFromExcel.readData(1, 0));
		driver.findElement(LoginPage.passWord()).sendKeys(FetchDataFromExcel.readData(1, 1));
		driver.findElement(LoginPage.submitBtn()).click();
		driver.findElement(LoginPage.hamburgerMenu()).click();
		
		
		
	}

}
