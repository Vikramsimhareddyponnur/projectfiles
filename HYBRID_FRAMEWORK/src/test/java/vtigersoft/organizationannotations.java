package vtigersoft;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import generic_utility.excelfileutility;
import generic_utility.java_utility;
import generic_utility.propertyfile_datafetching;
import generic_utility.webdriverutility;
import objectrepos.homepage;
import objectrepos.loginpage;
import objectrepos.neworganizationpage;
import objectrepos.organizationpage;

public class organizationannotations {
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
		else if (b.equalsIgnoreCase("edgedriver")) {
			driver=new EdgeDriver();
			
		}
	}
	//@BeforeTest
		@BeforeMethod
		public void tc3(WebDriver driver) throws Throwable {
			loginpage l=new loginpage(driver);
			
			
			String u = p.readdatafromproperty("url");
			String n = p.readdatafromproperty("un");
			String w = p.readdatafromproperty("pwd");
			l.logintoapp(n,w);
			
			
		
	}
		@Test
		public void tc4(WebDriver driver) throws Throwable {
			java_utility j=new java_utility();
			homepage h=new homepage(driver);
			h.clickonorg();
			organizationpage o=new  organizationpage(driver);
			o.lookupimag(driver);
			neworganizationpage no=new neworganizationpage(driver);
			
			String exptorg = e.readdatafromexcel("sheet1", 0, 0);
			no.getorgnameexpected(exptorg+j.getrandomnumber());
			no.getSavebtn();
		}
		//@AfterTest
		@AfterMethod
		public void tc5(WebDriver driver, WebElement admlink) {
			homepage h=new homepage(driver);
			h.logoutclick(admlink, driver);
			
		}
		@AfterClass
		public void tc6(WebDriver driver) {
			driver.close();
			
		}
		@AfterSuite
		public void tc7() {
			Reporter.log("close data base",true);
		}
		

}
