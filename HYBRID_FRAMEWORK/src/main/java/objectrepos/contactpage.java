package objectrepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactpage {
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")private WebElement contactlooupimg;
	public contactpage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	public WebElement getContactlooupimg() {
		return contactlooupimg;
	}
public void lookupimgcontact(WebDriver driver) {
	contactlooupimg.click();
}
}
