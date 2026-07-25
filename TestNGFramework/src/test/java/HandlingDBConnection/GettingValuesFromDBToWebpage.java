package HandlingDBConnection;

import java.sql.SQLException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GettingValuesFromDBToWebpage {

	public static void main(String[] args) throws SQLException {
	
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Register.html");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@placeholder=\"First Name\"]")).sendKeys(CreateConnection.dbConnection(2).toString());
        driver.findElement(By.xpath("//textarea[@rows=\"3\"]")).sendKeys(CreateConnection.dbConnection(3).toString());      
	}
}
