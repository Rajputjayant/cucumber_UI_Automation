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
import utils.TestContextSetup;

public class LandingPageStepDefinition {
//public  WebDriver driver;  
public String landingProductName;
public String offerPageProductName;
public TestContextSetup testContextSetup;

public LandingPageStepDefinition(TestContextSetup testContextSetup)
{
	this.testContextSetup=testContextSetup;
}
// dependency injection by Spring Framework , EJB
	
	 @Given("User is on GreenCart Landing page")
	public void user_is_on_green_cart_landing_page() {
		 testContextSetup.driver = new ChromeDriver();// driver gets life
		 testContextSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	   
	}
	 @When("user searched with shortname {string} and extracted actual name of product")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
	//	 LandingPage landingPage = new LandingPage(testContextSetup.driver);
		 LandingPage landingPage =testContextSetup.pageObjectManager.getLandingPage();
		 landingPage.searchItem(shortName);
		// testContextSetup.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
	    Thread.sleep(2000);
	    testContextSetup.landingProductName= landingPage.getProductName().split("-")[0].trim();
	 //   testContextSetup.landingProductName= testContextSetup.driver.findElement(By.xpath("//h4[@class='product-name']")).getText().split("-")[0].trim();
	    System.out.println(testContextSetup.landingProductName +" is extracted from Home Page ");
	}	
}
