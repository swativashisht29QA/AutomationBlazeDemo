package com.BlazeApp.TestCases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.BlazeApp.BaseClass.BaseClass;

public class ConfirmationPageTest extends BaseClass {
	@BeforeClass
	public void pageSetup()
	
	
	{
		hp.selectFromPort("Mexico City");
		hp.selctToPort("New York");
		hp.clickonFindFlight();
		rp.chooseFlight("United Airlines");
		pp.enterFname("Swati");
		pp.enterAdd("Indirapuram");
		pp.enterCity("Ghaziabad");
		pp.enterState("Uttar Pradesh");
		pp.enterZipCode("201020");
		pp.enterCardType("American Express");
		pp.enterCardNumber("3646575757");
		pp.enterCardMonth("7");
		pp.enterCardYear("2034");
		pp.enterName("Swati Vashisht");
		pp.clickRememberme();
		pp.doPurchase();
		
	}
  @Test
  public void validateURL() {
	  
	  String appUrl= cp.getURl();
	 // Assert.assertTrue(appUrl.contains("https://blazedemo.com/confirmation.php"));
	  Assert.assertEquals(appUrl, "https://blazedemo.com/confirmation.php");
	  System.out.println("URL Matching :"+ appUrl);
  }
  @Test
  public void validateTitle()
  {
	  String appTitle= cp.getTitle();
	  Assert.assertTrue(appTitle.contains("BlazeDemo Confirmation"));
	  System.out.println("Title Matching:"+ appTitle);
  }
  @Test
  public void verifyConfirmationDetails()
  {
	 
	  String msg= cp.successMsg();
	  String cid= (String) cp.testId();
	  String cstatus=cp.testStatus();
	  String camount= cp.testAmount();
	  String maskedCard=cp.testCardNumber();
	  String cexp= (String) cp.testExp();
	  String authCode=cp.testAuthCode();
	  String date= (String) cp.testdate();
	  
	  
	  SoftAssert softAssert = new SoftAssert();
	  
	  softAssert.assertEquals(msg, "Thank you for your purchase today!");
	  
	  softAssert.assertNotNull(cid, "id is null");
	
	  softAssert.assertEquals(cstatus, "PendingCapture","Status is not confirmed");
	 
	  softAssert.assertEquals(camount, " 914.76 USD", "amount do not match");
	 
	  softAssert.assertTrue(maskedCard.endsWith("4567"),"Card do not Match!");
	
      softAssert.assertEquals(cexp, "09/2025", "Expiration date do not match");
      
      softAssert.assertEquals(authCode, "888888");
      
      softAssert.assertEquals(date,"Fri, 30 Jan 2026 13:00:11 +0000");
      
      
	  
      softAssert.assertAll();
	  
  }
  
}

