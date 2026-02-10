package com.BlazeApp.TestCases;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.BlazeApp.BaseClass.BaseClass;

public class ReservePageTest extends BaseClass {
	
	
	@BeforeClass
	public void pageSetup()
	{
		hp.selectFromPort("Mexico City");
		hp.selctToPort("New York");
		hp.clickonFindFlight();
	}
  @Test(priority=1)
  public void verifyTotalSerach() 
  {
	  
	  int actCount=rp.gettotalSearch();
	  Assert.assertEquals(actCount, 5);
	  System.out.println("Total Airline Count is:"+actCount);
  }
  
  @Test(priority=2)
public void verifyAirlineDetails()
  {
	  rp.getallAirlines();
	  
  }
  
  @Test(priority=3)
public void chooseFlight() 
  {
	rp.chooseFlight("United Airlines");  
	  
  }
}
