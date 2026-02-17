package vtigersoft;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import generic_utility.excelfileutility;
import generic_utility.java_utility;
import generic_utility.propertyfile_datafetching;
import objectrepos.contactinfopage;
import objectrepos.contactpage;
import objectrepos.homepage;
import objectrepos.loginpage;
import objectrepos.newcontactpage;

public class contacttest {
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
		
		
	}
	else if (b.equalsIgnoreCase("edgedriver")) {
		driver=new EdgeDriver();
	}
	driver.get(u);
	
	loginpage l=new loginpage(driver);
	l.logintoapp(n, w);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
	homepage h=new homepage(driver);
	h.clickoncontact();
	contactpage c=new contactpage(driver);
	Thread.sleep(3000);
	
	newcontactpage ni=new newcontactpage(driver);
	c.lookupimgcontact(driver);
	Thread.sleep(3000);
	excelfileutility e=new excelfileutility();
	String names = e.readdatafromexcel("sheet2", 0,0);
	ni.namecontact(names+j.getrandomnumber());
	ni.getSavebton();
	contactinfopage ci=new contactinfopage(driver);
	String s1 = ci.contacttext();
	if(s1.contains(names)) {
		System.out.println("testcase is pass");
	}
	
	else {
		System.out.println("testcase is fail");
	}

}
}
