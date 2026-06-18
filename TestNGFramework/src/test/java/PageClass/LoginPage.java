package PageClass;

import org.openqa.selenium.By;

public class LoginPage {
	
	public static By hamburgerMenu()
	{
	
		return By.xpath("//a[@class='btn btn-dark btn-lg toggle']");
		
	}

	public static By loginBtn()
	{
		return By.xpath("//*[text()='Login']");
	}
	
	public static By userName()
	{
	    return By.xpath("//input[@name='username']");
	}
	
	public static By passWord()
	{
	    return By.xpath("//input[@name='password']");
	}
	
	public static By submitBtn()
	{
	    return By.cssSelector("#btn-login");
	}
}
