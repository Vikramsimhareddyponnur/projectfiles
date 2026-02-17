package objectrepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class newopprnituepage {
	@FindBy(xpath = "//input[@name='potentialname']")private WebElement oppname;
	@FindBy(xpath = "//input[@id='related_to_display']")private WebElement related;
	@FindBy(xpath = "//img[@src='themes/softed/images/select.gif']")private WebElement relatedimg;
	@FindBy(xpath = "//a[@id='1']")private WebElement  relatedsearchbox;
	@FindBy(xpath = "//input[@name='search']")private WebElement relatedbtn;
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")private WebElement savebton;
	public newopprnituepage(WebDriver driver) {
		PageFactory.initElements( driver,this);
		
	}
	public WebElement getOppname() {
		return oppname;
	}
	public WebElement getRelated() {
		return related;
	}
	public WebElement getRelatedimg() {
		return relatedimg;
	}
	public WebElement getRelatedsearchbox() {
		return relatedsearchbox;
	}
	public WebElement getRelatedbtn() {
		return relatedbtn;
	}
	public WebElement getSavebton() {
		return savebton;
	}
	public void nameoppornitue(String nameopp) {
		oppname.sendKeys(nameopp);
	}
	public void imgrelatedlookup(WebDriver driver) {
		relatedimg.click();
	}
	public void relatedname(String namerelateed) {
		related.sendKeys(namerelateed);
}
	public void relatedclickbox(String driver) {
		relatedsearchbox.click();
	}
	public void opsave(WebDriver driver) {
		savebton.click();
	}
}