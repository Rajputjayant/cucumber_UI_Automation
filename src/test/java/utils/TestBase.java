package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestBase {
	
	public WebDriver driver;
	
	public WebDriver WebDriverManager()
	{
		 if(driver==null) {
	     driver = new ChromeDriver();// driver gets life
		 driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		 }
		 return driver;
	}

}
