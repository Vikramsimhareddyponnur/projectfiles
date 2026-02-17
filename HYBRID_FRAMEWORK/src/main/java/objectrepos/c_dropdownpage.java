package objectrepos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import generic_utility.webdriverutility;



public class c_dropdownpage extends webdriverutility  {
	@FindBy(xpath = "//select[@id='endhr']")private WebElement datedropdown;
	@FindBy(xpath = "//select[@id='endfmt']")private WebElement timedorpdown;
	public c_dropdownpage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	public WebElement getDatedropdown() {
		return datedropdown;
	}
	public WebElement getTimedorpdown() {
		return timedorpdown;
	}
	public void datelb(WebDriver driver) {
		WebElement d = driver.findElement(By.xpath("//select[@id='endhr']"));
		Select s=new Select(d);
		s.selectByVisibleText("09");
		datedropdown.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	public void timedrp(WebDriver driver) {
		WebElement t = driver.findElement(By.xpath("//select[@id='endfmt']"));
		Select s1=new Select(t);
		s1.selectByVisibleText("PM");
		timedorpdown.click();
	}
	
	

}
