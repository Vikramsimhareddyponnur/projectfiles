package practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import generic_utility.excelfileutility;
import generic_utility.java_utility;
import generic_utility.propertyfile_datafetching;
import objectrepos.contactpage;
import objectrepos.homepage;
import objectrepos.loginpage;
import objectrepos.newcontactpage;
import objectrepos.newopprnituepage;
import objectrepos.neworganizationpage;
import objectrepos.opportunitepage;
import objectrepos.organizationinformationpage;
import objectrepos.organizationpage;
import practice_repose.organization1page;

public class vitgeractions {
	public static void main(String[] args) throws Throwable {
		propertyfile_datafetching p=new propertyfile_datafetching();
		java_utility j=new java_utility();
		String b = p.readdatafromproperty("browsername");
		String u = p.readdatafromproperty("url");
		String n = p.readdatafromproperty("un");
		String w = p.readdatafromproperty("pwd");
		WebDriver driver=null;
		if(b.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			driver.get(u);
			
		}
		else if (b.equalsIgnoreCase("edgedriver")) {
			driver=new EdgeDriver();
		}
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
			System.out.println("testcase is pass");
		}
		else  {
			System.out.println("testcase is fail");			
		}
		
		h.clickoncontact();
		contactpage c=new contactpage(driver);
		Thread.sleep(3000);
		
		newcontactpage ni=new newcontactpage(driver);
		c.lookupimgcontact(driver);
		Thread.sleep(3000);
		String names = e.readdatafromexcel("sheet2", 0,0);
		ni.namecontact(names+j.getrandomnumber());
		ni.getSavebton();
		h.clicopputi();
		opportunitepage oi=new opportunitepage(driver);
		oi.loopupopp(driver);
		newopprnituepage ne=new newopprnituepage(driver);
		String op = e.readdatafromexcel("sheet1", 1,0);
		ne.nameoppornitue(op+j.getrandomnumber());
		String ro = e.readdatafromexcel("sheet1", 0, 0);
		//ne.relatedname(ro+j.getrandomnumber());
h.getSingclick();
	}
	

}
