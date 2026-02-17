package practice_repose;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.excelfileutility;
import generic_utility.java_utility;

public class organitonpage extends java_utility {
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")private WebElement orgimg;
	@FindBy(xpath = "//input[@name='accountname']")private WebElement orgname;
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")private WebElement savebtn;
	public organitonpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	public WebElement getOrgimg() { 
		return orgimg;
	}
	public WebElement getOrgname() {
		return orgname;
	}
	public WebElement getSavebtn() {
		return savebtn;
	}
	public void orgaction(WebDriver driver) {
		orgimg.click();
		
	}
	public void orgdetails(WebDriver driver) throws Throwable {
		excelfileutility e=new excelfileutility();
		String o = e.readdatafromexcel("sheet1", 0, 0);
		Object r = getrandomnumber();
		orgname.sendKeys(o+r);
	}


}
