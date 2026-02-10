package com.BlazeApp.BaseClass;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.BlazeApp.Pages.Confirmation;
import com.BlazeApp.Pages.HomePage;
import com.BlazeApp.Pages.PurchasePage;
import com.BlazeApp.Pages.ReservePage;

public class BaseClass {

	public WebDriver driver;
	public HomePage hp;
	public ReservePage rp; 
	public PurchasePage pp;
	public Confirmation cp;
	 
	@BeforeClass
	 
	public void setup()
	{
		driver= new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		//driver.manage().window().maximize();
		driver.get("https://blazedemo.com/");
		hp =new HomePage(driver);
		rp =new ReservePage(driver);
		pp =new PurchasePage(driver); 
		cp =new Confirmation(driver);
	}
	
	//@AfterClass
	
	/*public void tearDown()
	{
		driver.quit();
	}*/
}

