package PageClass;

import org.openqa.selenium.By;

public class BookedAppointmentPage {
	
	public static By hburgerMenu()
	{
		return By.xpath("//a[@class='btn btn-dark btn-lg toggle']");
	}
	
	public static By history()
	{
		return By.xpath("//a[text()='History']");
	}
	
	public static By homePageBtn()
	{
		return By.xpath("//a[text()='Go to Homepage']");
	}
	
	public static By makeApptBtn()
	{
		return By.xpath("//a[text()='Make Appointment']");
	}
	
	public static By comment1()
	{
		return By.xpath("//p[text()='Need to visit Mr. Rajasekaran ENT']");
	}
	
	public static By comment2()
	{
		return By.xpath("//p[text()='Need to visit Mrs. Shifana MBBS']");
	}
	
	public static By panelInfo()
	{
		return By.xpath("//div[@class='panel panel-info']");
	}
	
	
	

}
