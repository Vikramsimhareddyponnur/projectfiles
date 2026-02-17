package vtigersoft;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import generic_utility.excelfileutility;
import generic_utility.excelfileutility1;
import generic_utility.java_utility;
import generic_utility.propertyfile_datafetching;
import generic_utility.webdriverutility;
import objectrepos.addcalanderpage;
import objectrepos.c_dropdownpage;
import objectrepos.calanderpage;
import objectrepos.lbevent;
import objectrepos.loginpage;

public class calander extends webdriverutility     {
	@Test
	public void tc1() throws Throwable {
		propertyfile_datafetching p=new propertyfile_datafetching();
		java_utility j=new java_utility();
		String b = p.readdatafromproperty("browsername");
		String u = p.readdatafromproperty("url");
		String n = p.readdatafromproperty("un");
		String w = p.readdatafromproperty("pwd");
		WebDriver driver=null;
		excelfileutility e=new excelfileutility();
		excelfileutility1 e1=new excelfileutility1();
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
		
		calanderpage c=new calanderpage(driver);
		c.calanderclick(driver);
		addcalanderpage a=new addcalanderpage(driver);
		a.callbtn(driver);
		
		String expetname = e.readdatafromexcel("sheet1", 0, 0);
		a.eventname(expetname);
		
		c_dropdownpage d=new c_dropdownpage(driver);
		d.datelb(driver);
		WebElement ti = driver.findElement(By.id("endhr"));
		double to = e1.treadnumeric("sheet3", 0, 0);
		HandleDropDown2(ti, u, to);
		
		a.getSavebton();
		
		
	}

}
