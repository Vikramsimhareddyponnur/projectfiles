package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import generic_utility.java_utility;
import generic_utility.propertyfile_datafetching;
import generic_utility.webdriverutility;
import net.bytebuddy.asm.Advice.Enter;

public class create_org2 {

	public static void main(String[] args) throws Throwable {
		java_utility j=new java_utility();
		Object o = j.getrandomnumber();
		
		propertyfile_datafetching f=new propertyfile_datafetching();
		String r = f.readdatafromproperty("browser");
		  String e = f.readdatafromproperty("url");
		WebDriver driver=null;
		
		if(r.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			driver.get(e);
			
		}
		else if(r.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		else if(r.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else {
			System.out.println("succefuled launched");
		}
	webdriverutility w=new webdriverutility();
		w.maxmizedwindow(driver);
		
	
		driver.findElement(By.name("user_name")).sendKeys("admin",Keys.TAB,"admin",Keys.ENTER);
		

	}
	

}
