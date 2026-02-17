package objectrepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.webdriverutility;

public class homepage extends webdriverutility{
	@FindBy(xpath = "//img[@src='themes/softed/images/Home.PNG']")private WebElement homeclick;
	@FindBy(xpath = "//a[.='Organizations']")private WebElement  orgclick;
	@FindBy(xpath = "//a[@href='index.php?module=Contacts&action=index']")private WebElement contclick;
	@FindBy(xpath = "//a[.='Opportunities']")private WebElement oppuclick;
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")private WebElement admlink;
	@FindBy(xpath = "//a[.='Sign Out']")private WebElement singoutclick;
	public homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	public WebElement getHomeclick() {
		return homeclick;
	}
	public WebElement getOrgclick() {
		return orgclick;
	}

	public WebElement getContclick() {
		return contclick;
	}
	public WebElement getOppuclick() {
		return oppuclick;
	}
	public WebElement getAdmlink() {
		return admlink;
	}
	public WebElement getSingclick() {
		return singoutclick;
	}
	public void clickonorg() {
		orgclick.click();
	}
	public void clickoncontact() {
		contclick.click();
	}
	public void clicopputi() {
		oppuclick.click();
	}
	public void logoutclick( WebElement  element,WebDriver driver) {
		mouseactions(driver,admlink);
		singoutclick.click();
	}
}
