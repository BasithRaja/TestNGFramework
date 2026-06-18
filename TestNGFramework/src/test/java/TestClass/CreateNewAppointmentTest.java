package TestClass;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClass.CreateNewAppointmentPage;
import Utilities.BaseClass;
import Utilities.ListenersImplementation;


@Listeners(ListenersImplementation.class)
public class CreateNewAppointmentTest extends BaseClass {
	
	@DataProvider(name="bookAppointment")
	public static Object [][] dpMethod()
	{
		return new Object[][]
				{
				{"22/06/2026","Need to visit Mr. Rajasekaran ENT"},
				{"22/06/2026","Need to visit Mrs. Shifana MBBS"}
				};			
	}

	@Test(dataProvider="bookAppointment",groups="sanity",retryAnalyzer=Utilities.RetryAnalyzer.class,timeOut=20000)
	public static void createNewAppointment(String date, String description) throws IOException, InterruptedException
	{
		LoginTest.executeLogin();
		
		WebElement ele = driver.findElement(CreateNewAppointmentPage.facilityName());
		Select oselect = new Select(ele);
		oselect.selectByIndex(1);
		
		driver.findElement(CreateNewAppointmentPage.apptDate()).sendKeys(date);
		driver.findElement(CreateNewAppointmentPage.apptDetails()).sendKeys(description);
		driver.findElement(CreateNewAppointmentPage.btnAppointment()).click();
		
		Boolean flag1 = driver.findElement(CreateNewAppointmentPage.validateAppt()).isDisplayed();
		Boolean flag2 = driver.findElement(CreateNewAppointmentPage.validateMsg()).isDisplayed();
		if (flag2 && flag2 == true) {
			System.out.println("Test Case Passed");
		} else {
			System.out.println("Test Case Failed");
		}
	}
	
	
}
