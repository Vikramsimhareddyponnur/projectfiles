package practice;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import generic_utility.vtigerfetching;

public class vtiger_fetching {

	public static void main(String[] args) throws Throwable {
		
		vtigerfetching v=new vtigerfetching ();
		String d = v.readdataproferty1("url");
		
			WebDriver driver=new FirefoxDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get(d);
			String i = v.readnotepad("un", "pwd");
			driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(i);
			driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(i);
			driver.findElement(By.xpath("//input[@type='submit']")).click();
			driver.findElement(By.xpath("//a[.='Organizations']")).click();
			driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
			
			String o = v.readdadaexcel("sheet1", 0, 0);
			Random r=new Random();
			int u = r.nextInt(100);
			driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(o+u);
			
			Thread.sleep(3000);
			driver.findElement(By.xpath("//a[@href='index.php?module=Contacts&action=index']")).click();
			driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
			String c = v.readdadaexcel("sheet1", 0, 1);
			driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys(c+u);
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			
	

	}
}


