package TestClass;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ConstantsData.ConstantData;
import PageClass.BookedAppointmentPage;
import PageClass.CreateNewAppointmentPage;
import PageClass.LoginPage;
import Utilities.BaseClass;
import Utilities.ListenersImplementation;

@Listeners(ListenersImplementation.class)
public class BookedAppointmentTest extends BaseClass {

	
	@Test(groups="sanity",retryAnalyzer=Utilities.RetryAnalyzer.class,timeOut=20000)
	public void bookedApptValidation() throws IOException, InterruptedException
	{
		
		LoginTest.executeLogin();
		
		WebElement ele1 = driver.findElement(CreateNewAppointmentPage.facilityName());
		Select oselect = new Select(ele1);
		oselect.selectByIndex(1);
		
		driver.findElement(CreateNewAppointmentPage.apptDate()).sendKeys(ConstantData.DATE1);
		driver.findElement(CreateNewAppointmentPage.apptDetails()).sendKeys(ConstantData.COMMENT1);
		driver.findElement(CreateNewAppointmentPage.btnAppointment()).click();
		
		
		driver.findElement(BookedAppointmentPage.homePageBtn()).click();
		driver.findElement(BookedAppointmentPage.makeApptBtn()).click();
		
		WebElement ele2 = driver.findElement(CreateNewAppointmentPage.facilityName());
		Select oeselect = new Select(ele2);
		oeselect.selectByIndex(2);
		
		driver.findElement(CreateNewAppointmentPage.apptDate()).sendKeys(ConstantData.DATE2);
		driver.findElement(CreateNewAppointmentPage.apptDetails()).sendKeys(ConstantData.COMMENT2);
		driver.findElement(CreateNewAppointmentPage.btnAppointment()).click();
		
		driver.findElement(LoginPage.hamburgerMenu()).click();
		driver.findElement(BookedAppointmentPage.history()).click();
		
		String x = driver.findElement(BookedAppointmentPage.comment1()).getText();
		String y = driver.findElement(BookedAppointmentPage.comment2()).getText();
		
		Assert.assertEquals(x, ConstantData.COMMENT1);
		Assert.assertEquals(y, ConstantData.COMMENT2);
		
		List panel = driver.findElements(BookedAppointmentPage.panelInfo());
		int panelCount = panel.size();
		
		Assert.assertEquals(panelCount, 2);
		
		
		
	}
}
