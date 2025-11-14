package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class OfferPageStepDefinition {
// Single responsibility Principle	
// loosly coupled	
// Factory Design Pattern 		
public String offerPageProductName;
TestContextSetup testContextSetup;
PageObjectManager pageObjectManager;
	
public OfferPageStepDefinition(TestContextSetup testContextSetup)
{
	this.testContextSetup=testContextSetup;
}
	

	 @Then("user searched for {string} shortname in offers page")
	public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws InterruptedException {
	    // offer page->enter->grab text
	   switchToOfferPage();
	   OffersPage offerPage = new OffersPage(testContextSetup.driver);
	   offerPage.searchItem(shortName);
//	   testContextSetup.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
	   offerPageProductName= offerPage.getProductName();
//	   offerPageProductName= testContextSetup.driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
	   Thread.sleep(2000);
	}
	public void switchToOfferPage()
	{
		// if switched to offer page->skip below part
  //		if(testContextSetup.driver.getCurrentUrl().equalsIgnoreCase("https://rahulshettyacademy.com/seleniumPractise/#/offers"))
	//	 testContextSetup.driver.findElement(By.linkText("Top Deals")).click();
		//   LandingPage LandingPage = new LandingPage(testContextSetup.driver);
		//   landingPage.selectTopDeals();
		//   pageObjectManager= new PageObjectManager(testContextSetup.driver);
		//   LandingPage landingPage= pageObjectManager.getLandingPage();
		   LandingPage landingPage = testContextSetup.pageObjectManager.getLandingPage();
		   landingPage.selectTopDeals();
//		   Set<String> s1 = testContextSetup.driver.getWindowHandles();
//		   Iterator<String> i1 = s1.iterator();
//		   String parentWindow=i1.next();
//		   String childWindow= i1.next();
//		   testContextSetup.driver.switchTo().window(childWindow);
		   testContextSetup.genericUtils.SwitchWindowToChild();
	}
	 @Then("validate product name in offer page matches with Landing Page")
	 public void validate_product_name_in_offer_page()
	 {
		 Assert.assertEquals(offerPageProductName, testContextSetup.landingProductName);
	 }
}
