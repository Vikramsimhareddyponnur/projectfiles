package objectrepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.webdriverutility;

public class addcalanderpage extends webdriverutility {
	@FindBy(xpath = "(//img[@src='themes/images/cal_add.gif'])[1]")private WebElement addcallbtn;
	@FindBy(xpath = "//input[@name='subject']")private WebElement addeventbtn;
	@FindBy(xpath = "(//input[@type='submit'])[1]")private WebElement savebton;
	public addcalanderpage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	public WebElement getAddcallbtn() {
		return addcallbtn;
	}
	public WebElement getAddeventbtn() {
		return addeventbtn;
	}
	public WebElement getSavebton() {
		return savebton;
	}
	public void callbtn(WebDriver driver) {
		mouseactions(driver, addcallbtn);
		addcallbtn.click();
	}
	public void eventname(String nameevent) {
		addeventbtn.sendKeys(nameevent);
		savebton.click();
	}
	
	
	

}
