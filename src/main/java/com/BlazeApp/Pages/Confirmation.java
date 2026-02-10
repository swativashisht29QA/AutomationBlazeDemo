package com.BlazeApp.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BlazeApp.BaseClass.BaseClass;

public class Confirmation  {

	private WebDriver driver;
	
	public Confirmation(WebDriver driver)
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);	
	}
	public String getURl()
	{
		return driver.getCurrentUrl();
	}
	
	public String getTitle()
	{
		return driver.getTitle();
	}
	
	@FindBy(xpath="//h1")
	WebElement text;
	
	@FindBy(xpath="//td[text()='Id']/following-sibling::td")
	WebElement id;
	
	@FindBy(xpath="//td[text()='Status']/following-sibling::td")
	WebElement status;
	
	@FindBy(xpath="//td[text()='Amount']/following-sibling::td")
	WebElement amount;
	
	@FindBy(xpath="//td[text()='Card Number']/following-sibling::td")
	WebElement cardNum;
	
	@FindBy(xpath="//td[text()='Expiration']/following-sibling::td")
	WebElement exp;
	
	@FindBy(xpath="//td[text()='Auth Code']/following-sibling::td")
	WebElement auth;
	
	@FindBy(xpath="//td[text()='Date']/following-sibling::td")
	WebElement date;
	
	
	
	public String successMsg()
	{
		return text.getText();
	}
	public String testId()
	{
		return id.getText();
	}
	
	public String testStatus()
	{
		return status.getText();
	}
	public String testAmount()
	{
		return amount.getText();
	}
	public String testCardNumber()
	{
		return cardNum.getText();
	}
	public String testExp()
	{
		return exp.getText();
	}
	public String testAuthCode()
	{
		return auth.getText();
	}
	public String testdate()
	{
		return date.getText();
	}
	
	
	
	
	
	
}
