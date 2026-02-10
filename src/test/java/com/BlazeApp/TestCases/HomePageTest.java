package com.BlazeApp.TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.BlazeApp.BaseClass.BaseClass;

public class HomePageTest extends BaseClass 
{
  @Test(priority=1)
  public void verifyUrl()
  {
	 String actUrl=hp.getURL();
	 Assert.assertTrue(actUrl.contains("blaze"));
	 System.out.println("Url match: "+actUrl);
  }
  
  @Test(priority=2)
  public void verifyTitle()
  {
	 String actTitle=hp.getTitle();
	 Assert.assertTrue(actTitle.contains("Blaze"));
	 System.out.println("Title match"+actTitle);
  }
  
  
  @Test(priority=3)
  public void validateFindFlight()
  {
	  hp.selectFromPort("Mexico City");
	  hp.selctToPort("New York");
	  hp.clickonFindFlight();
  }
  
}