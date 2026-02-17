package practice_repose;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.excelfileutility;
import generic_utility.java_utility;

public class contactpage extends java_utility{
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")private WebElement contactimg;
	@FindBy(xpath = "//input[@name='lastname']")private WebElement lastname;
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")private WebElement savebtn;
	public contactpage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public WebElement getContactimg() {
		return contactimg;
	}
	public WebElement getLastname() {
		return lastname;
	}
	public WebElement getSavebtn() {
		return savebtn;
	}
	public void contactlogo(WebElement element ) {
		contactimg.click();
	}
	public void contactdetl(WebDriver driver) throws Throwable {
		excelfileutility e1=new excelfileutility();
		String d = e1.readdatafromexcel("sheet1", 0, 2);
		Object r1 = getrandomnumber();
		lastname.sendKeys(d+r1);
	}
	public void saveclick(WebDriver driver) {
		savebtn.click();
	}

}
