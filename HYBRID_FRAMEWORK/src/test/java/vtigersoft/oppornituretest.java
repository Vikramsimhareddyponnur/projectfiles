package vtigersoft;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import generic_utility.excelfileutility;
import generic_utility.java_utility;
import generic_utility.propertyfile_datafetching;
import objectrepos.homepage;
import objectrepos.loginpage;
import objectrepos.newopprnituepage;
import objectrepos.opportunitepage;

public class oppornituretest {
	@Test
	public void tc3() throws Throwable {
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
		h.clicopputi();
		opportunitepage oi=new opportunitepage(driver);
		oi.loopupopp(driver);
		newopprnituepage ne=new newopprnituepage(driver);
		excelfileutility e=new excelfileutility();
		String op = e.readdatafromexcel("sheet1", 1,0);
		ne.nameoppornitue(op+j.getrandomnumber());
		String ro = e.readdatafromexcel("sheet1", 0, 0);
		ne.imgrelatedlookup(driver);
		ne.relatedname(ro);
		ne.getSavebton();
	}

}
