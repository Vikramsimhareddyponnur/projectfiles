package objectrepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.propertyfile_datafetching;

public class loginpage {
	@FindBy(xpath = "//input[@name='user_name']")private WebElement untext;////input[@name='user_name']
	@FindBy(xpath = "//input[@name='user_password']")private WebElement pwdtext;
	@FindBy(xpath = "//input[@type='submit']")private WebElement loginbuton;
	public loginpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getUntext() {
		return untext;
	}
	public WebElement getPwdtext() {
		return pwdtext;
	}
	public WebElement getLodinbuton() {
		return loginbuton;
	}
	public void logintoapp(String un,String pwd) throws Throwable {
		
		untext.sendKeys(un);
		pwdtext.sendKeys(pwd);
		loginbuton.click();
	
		
		
	}
	

}
