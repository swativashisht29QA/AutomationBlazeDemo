package com.BlazeApp.Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ISelect;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

	private WebDriver driver;
	
	public HomePage(WebDriver driver) {
	
		this .driver= driver;
		PageFactory.initElements(driver,this);
}
	@FindBy(name="fromPort")
	private WebElement fromPortEle ;
	@FindBy(name="toPort")
	private WebElement toPortEle;
	@FindBy(xpath="//input[@type='submit']")
	WebElement findFlightsBtn;
	public String getURL()
	{
		return driver.getCurrentUrl();
	}
	public String getTitle()
	{
		return driver.getTitle();
	}
	public void selectFromPort(String city)
	{
		ISelect sc= new Select(fromPortEle);
		sc.selectByVisibleText(city);
	}
	public void selctToPort(String city)
	{
		Select sc= new Select(toPortEle);
		List<WebElement> options= sc.getOptions();
		System.out.println("Total options are:" +options.size());
		for(WebElement i:options)
		{ 
			System.out.println(i.getText());
			if(i.getText().contains(city))
			{
				i.click();
				break;
			}
		}
		
	}
	
	public ReservePage clickonFindFlight() {
	
	
	findFlightsBtn.click();
	return new ReservePage(driver);
	}
}

