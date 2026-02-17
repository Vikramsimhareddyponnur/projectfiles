package practice1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.v108.browser.Browser;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import generic_utility.webdriverutility;
import practice_genericutility.propertyfiledatautility;

public class cereate_org {

	public static void main(String[] args) throws Throwable {

		propertyfiledatautility p= new propertyfiledatautility();
		String r = p.readdatapropertyfiles( "browser");
		String e = p.readdatapropertyfiles("url");
		WebDriver driver=null;
		if(r.equalsIgnoreCase("firefox")) {
			driver=new  FirefoxDriver();
			driver.get(e);
		}
		else if(r.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		driver.findElement(By.name("user_name")).sendKeys("admin",Keys.TAB,"admin",Keys.ENTER);
		webdriverutility w=new webdriverutility();
		w.maxmizedwindow(driver);

	}

}
