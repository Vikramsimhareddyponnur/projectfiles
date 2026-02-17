package practice1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import generic_utility.excelfileutility;
import generic_utility.iconstantutility;
import generic_utility.java_utility;
import generic_utility.propertyfile_datafetching;
import generic_utility.webdriverutility;

public class a_organtion {

	public static void main(String[] args) throws Throwable {
		propertyfile_datafetching p=new  propertyfile_datafetching();
		String t = p.readdatafromproperty("browser");
		String s = p.readdatafromproperty("url");
		String s1 = p.readdatafromproperty("un");
		java_utility j=new java_utility();
		Object f = j.getrandomnumber();
		excelfileutility  e=new excelfileutility();
		webdriverutility w=new webdriverutility();
		WebDriver driver=null;
		if(t.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			driver.get(s);
		}
		else if(t.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		driver.findElement(By.name("user_name")).sendKeys(s1,Keys.TAB,"admin",Keys.ENTER);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[.='Organizations']")).click();
		
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		String y = e.readdatafromexcel("sheet1", 0, 0);
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(y+f);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[.='Contacts']")).click();
		
		
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		String d = e.readdatafromexcel("sheet1", 0, 1);
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(d+y);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		
		
		
		
		
		
		
		

	}

}
