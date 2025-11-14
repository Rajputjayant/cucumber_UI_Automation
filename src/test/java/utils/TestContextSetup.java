package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pageObjects.PageObjectManager;

public class TestContextSetup {
	public  WebDriver driver;  
	public String landingProductName;
	public PageObjectManager pageObjectManager;
	public TestBase testBase;
	public GenericUtils genericUtils;
	public TestContextSetup()
	{
//		pageObjectManager= new PageObjectManager(driver);// Earlier before testBase class
		testBase=new TestBase();
		pageObjectManager= new PageObjectManager(testBase.WebDriverManager());
		genericUtils= new GenericUtils(testBase.WebDriverManager());
	}
}
