package practice_genericutility;

import org.openqa.selenium.WebDriver;

public class webdriverutility { 
	public void windowmaxmize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void windowminimize(WebDriver driver) {
		driver.manage().window().minimize();
	}
	

}
