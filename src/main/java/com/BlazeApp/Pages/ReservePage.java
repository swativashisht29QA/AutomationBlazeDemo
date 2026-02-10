package com.BlazeApp.Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ReservePage {

	private WebDriver driver;
	public ReservePage(WebDriver driver) 
	
		
		{
			this.driver= driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath="//table//tbody//tr")
		List<WebElement> totalSearchResult;
		
		@FindBy(xpath="//table//tbody//tr//td[3]")
		List<WebElement> allAirlines ;
		
		//@FindBy(xpath="//table//tr[2]//td[1]")
		//WebElement chooseFlight;
		
		public int gettotalSearch()
		
		{
			return totalSearchResult.size();
		}
		public void getallAirlines()
		{
			for(WebElement i:allAirlines)
		{
				System.out.println(i.getText());
				}
		}
		public void chooseFlight(String name)
		{
			int rowCount=0;
			for (WebElement i:allAirlines)
			{
				rowCount++;
				if(i.getText().contains(name))
				{

	System.out.println("Airlinefound at row:"+ rowCount);
	driver.findElement(By.xpath("//table//tr["+rowCount+"]//td//input")).click(); 
	break; 
				}
			}
		}
			
	}
	
	
