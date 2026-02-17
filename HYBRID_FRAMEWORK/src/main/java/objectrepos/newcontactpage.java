package objectrepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class newcontactpage {
	@FindBy(xpath = "//input[@name='lastname']")private WebElement contactname;
	@FindBy(xpath = "//input[@accesskey='S']")private WebElement savebton;
	public newcontactpage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	public WebElement getContactname() {
		return contactname;
	}
	public WebElement getSavebton() {
		return savebton;
	}
	public void namecontact(String lastname) {
		contactname.sendKeys(lastname);
		savebton.click();
		
	}

}
