package practice1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import generic_utility.propertyfile_datafetching;
import objectrepos.homepage;
import objectrepos.loginpage;
import objectrepos.neworganizationpage;
import practice_repose.contactpage;
import practice_repose.organitonpage;
import practice_repose.organization1page;

public class login1 {

private static WebElement elemnt;

public static void main(String[] args) throws Throwable {
			propertyfile_datafetching p=new propertyfile_datafetching();
		 String n = p.readdatafromproperty("un");
		String pw = p.readdatafromproperty("pwd");
			String u = p.readdatafromproperty("url");
			String r = p.readdatafromproperty("browser");
			WebDriver driver=null;
			 if(r.equalsIgnoreCase("firefox")) {
				 driver= new FirefoxDriver();
				 driver.get(u);
				 System.out.println("launch firefox" );
			 }
			 else  if(r.equalsIgnoreCase("edge")) {
				 driver=new EdgeDriver();
			 }
			 loginpage l=new loginpage(driver);
			l.logintoapp(n, pw);
			homepage h=new homepage(driver);
			Thread.sleep(3000);
			h.clickonorg();
			
			
			organitonpage a=new organitonpage(driver);
			a.orgaction(driver);
		a.orgdetails(driver);
			h.clickoncontact();
			h.clicopputi();
			h.logoutclick(elemnt, driver);
	}

}
