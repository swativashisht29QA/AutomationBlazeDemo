package com.BlazeApp.Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class PurchasePage {

	private WebDriver driver;
	public PurchasePage(WebDriver driver)
	{
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//input[@id='inputName']")
	WebElement fname;
	
	
	@FindBy(xpath="//input[@id='address']")
	WebElement add;
	
	@FindBy(xpath="//input[@id='city']")
	WebElement city;
	
	@FindBy(xpath="//input[@id='state']")
	WebElement state;
	
	@FindBy(xpath="//input[@id='zipCode']")
	WebElement zipCode;
	
	@FindBy(xpath="//select[@id='cardType']")
	WebElement cardType;
	
	@FindBy(xpath=("//input[@id='creditCardNumber']"))
	WebElement cardNumber;
	
	@FindBy(xpath="//input[@id='creditCardMonth']")
	WebElement month;
	
	@FindBy(xpath="//input[@id='creditCardYear']")
	WebElement year;
	
	@FindBy(xpath="//input[@id='nameOnCard']")
	WebElement cardName;
	
	@FindBy(xpath="//input[@id='rememberMe']")
	WebElement remember;
	
	@FindBy(css="input[type='submit']")
	WebElement purchase;
	
	
	public void enterFname(String name)
	{
		fname.sendKeys(name);
	}
	public void enterAdd(String Add)
	{
		add.sendKeys(Add);
	}
	public void enterCity(String ecity)
	{
		city.sendKeys(ecity);
	}
	public void enterState(String estate)
	{
		state.sendKeys(estate);	
	}
	public void enterZipCode(String zCode)
	{
		zipCode.sendKeys(zCode);
	   
		
	}
	public void enterCardType(String type) {
	
	
		Select sc= new Select(cardType);
		sc.selectByVisibleText(type);
	}
	
	public void enterCardNumber(String num)
	{
		cardNumber.sendKeys(num);
	}
	public void enterCardMonth(String cmonth) {
		
		month.sendKeys(cmonth);
	}
public void enterCardYear(String cyear) {
		
		year.sendKeys(cyear);
	}
public void enterName(String fullName)
    {
	cardName.sendKeys(fullName);
	}
	
public void clickRememberme()
    {
	remember.click();
    }
public void doPurchase()
    {
	purchase.click();
	}

}
