package objectrepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class opportunitepage {
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")private WebElement oppclick;
	public opportunitepage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	public WebElement getOppclick() {
		return oppclick;
	}
	public void loopupopp(WebDriver driver) {
		oppclick.click();
	}

}
