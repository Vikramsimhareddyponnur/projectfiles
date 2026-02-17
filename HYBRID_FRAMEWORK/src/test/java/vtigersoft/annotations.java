package vtigersoft;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import generic_utility.excelfileutility;
import generic_utility.java_utility;
import generic_utility.propertyfile_datafetching;
import objectrepos.homepage;
import objectrepos.loginpage;
import objectrepos.neworganizationpage;
import objectrepos.organizationinformationpage;
import objectrepos.organizationpage;

public class annotations {
	@BeforeSuite
	public void tc12() {
		Reporter.log("database",true);
	}
	@Test
	public void tc2() throws Throwable {
		propertyfile_datafetching p=new propertyfile_datafetching();
		java_utility j=new java_utility();
		String b = p.readdatafromproperty("browsername");
		String u = p.readdatafromproperty("url");
		String n = p.readdatafromproperty("un");
		String w = p.readdatafromproperty("pwd");
		WebDriver driver=null;
		if(b.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			//driver.get(u);
			
		}
		else if (b.equalsIgnoreCase("edgedriver")) {
			driver=new EdgeDriver();
		}
		driver.get(u);
		loginpage l=new loginpage(driver);
		l.logintoapp(n, w);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		homepage h=new homepage(driver);
		h.clickonorg();
		organizationpage o=new  organizationpage(driver);
		o.lookupimag(driver);
		neworganizationpage no=new neworganizationpage(driver);
		excelfileutility e=new excelfileutility();
		String exptorg = e.readdatafromexcel("sheet1", 0, 0);
		no.getorgnameexpected(exptorg+j.getrandomnumber());
		no.getSavebtn();
		
		organizationinformationpage i=new organizationinformationpage(driver);
		String g = i.getheadertxt();
		Thread.sleep(3000);
		if(g.contains(exptorg)) {
			System.out.println("test case is pass");
		}
		else  {
			System.out.println("testcase is fail");			
		}
		
		
	}
	

}
