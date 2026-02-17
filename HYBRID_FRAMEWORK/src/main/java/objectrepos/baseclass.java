package objectrepos;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import generic_utility.excelfileutility;
import generic_utility.java_utility;
import generic_utility.propertyfile_datafetching;
import generic_utility.webdriverutility;

public class baseclass {
	public webdriverutility w=new webdriverutility();
	public propertyfile_datafetching p=new propertyfile_datafetching();
	public java_utility j=new java_utility();
	public excelfileutility e=new excelfileutility();
	public WebDriver driver=null;
	public WebElement admlink=null;
	
	@BeforeSuite
	public void tc1() {
		Reporter.log("connect to db",true);
	}
	@org.testng.annotations.BeforeClass
	public void tc2() throws Throwable {
		
		String b = p.readdatafromproperty("browsername");
		String u = p.readdatafromproperty("url");
		String n = p.readdatafromproperty("un");
		String w = p.readdatafromproperty("pwd");
		 
		if(b.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			driver.get(u);
			
			
		}
		else if (b.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			
			
		}
	}
	//@BeforeTest
		@BeforeMethod
		public void tc3() throws Throwable {
			loginpage l=new loginpage(driver);
			
			
			String u1 = p.readdatafromproperty("url");
			String n = p.readdatafromproperty("un");
			String w = p.readdatafromproperty("pwd");
			
			l.logintoapp(n, w);
			
			
		
	}
		
		 
		@AfterMethod
		public void tc5( ) {
			
			homepage h=new homepage(driver);
			h.logoutclick( admlink,driver);
			
		}
		@AfterClass
		public void tc6() {
			
			driver.quit();
			
		}
		@AfterSuite
		public void tc7() {
			Reporter.log("close data base",true);
		}
		

}



