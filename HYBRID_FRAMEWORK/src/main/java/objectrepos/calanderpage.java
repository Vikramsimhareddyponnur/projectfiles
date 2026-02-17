package objectrepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class calanderpage {
	@FindBy(xpath = "//a[.='Calendar']")private WebElement clickoncalander;
	 
	public calanderpage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	public WebElement getClickoncalander() {
		return clickoncalander;
	}
	public void calanderclick(WebDriver driver) {
		clickoncalander.click();
	}

}
