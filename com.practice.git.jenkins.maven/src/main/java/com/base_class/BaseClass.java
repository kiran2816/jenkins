package com.base_class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
//import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.BeforeSuite;

import org.testng.annotations.Parameters;


public class BaseClass {
	public WebDriver driver;
	public static WebDriver sdriver;
	

	@Parameters("browser")
	@BeforeMethod(alwaysRun = true)
	public void confiueBS() {
		String browser=System.getProperty("browser","chrome");
		if(browser.equals("safari")) {
			driver = new SafariDriver();
		}
		else if(browser.equals("edge")) {
			driver = new EdgeDriver();
		}
		else if(browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		else {
			driver = new ChromeDriver();
		}
		
		sdriver=driver;
	}
	
	@AfterMethod(alwaysRun = true)
	public void configueAS() {
		driver.quit();
	}
}
