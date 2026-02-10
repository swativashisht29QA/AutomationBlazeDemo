package com.BlazeApp.TestCases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.BlazeApp.BaseClass.BaseClass;

public class PurchasePageTest extends BaseClass {
	
	@BeforeClass
	public void pageSetup()
	{
		hp.selectFromPort("Mexico City");
		hp.selctToPort("New York");
		hp.clickonFindFlight();
		rp.chooseFlight("United Airlines");
		
	}
  @Test
  public void flightPurchase() {
	  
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
	  String msg= cp.successMsg();
	  Assert.assertTrue(msg.contains("Thank you for your purchase today!"));
	  System.out.println("Payment is Successful");
	  	
  }
  
  /*@Test
  public void checkValidation()
  {
	  SoftAssert softassert= new SoftAssert();
	  pp.enterFname("Swati");
	  pp.enterAdd("Indirapuram");
	  pp.enterCity("Ghaziabad");
	  pp.enterState("Uttar Pradesh");
	  pp.enterZipCode("201020");
	  String zip= zipCode.getAttribute(zCode);
	  softassert.assertTrue(.contains("\\d+"));
	  
	  }*/
  @Test(enabled=false)
  
  public void validateNullForm()
  {
	 pp.doPurchase();
	 String currentURL= driver.getCurrentUrl();
	 Assert.assertTrue(currentURL.contains("purchase.php"),"Bug:Form was submitted with empty fields");
  }
}
