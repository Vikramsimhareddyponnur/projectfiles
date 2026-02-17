package objectrepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactinfopage {
	@FindBy(xpath = "//span[@class='dvHeaderText']")private WebElement contactheadertxt;
	public contactinfopage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	public WebElement getInfocontact() {
		return contactheadertxt;
	}
	public String contacttext() {
		return contactheadertxt.getText();
	}

}
