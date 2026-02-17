package vtigersoft;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import generic_utility.excelfileutility;
import generic_utility.java_utility;
import objectrepos.baseclass;
import objectrepos.homepage;
import objectrepos.neworganizationpage;
import objectrepos.organizationpage;

public class testclass extends baseclass{
	@Test
	public void tc4() throws Throwable {
		
		homepage h=new homepage(driver);
		h.clickonorg();
		organizationpage o=new  organizationpage(driver);
		o.lookupimag(driver);
		neworganizationpage no=new neworganizationpage(driver);
		
		String exptorg = e.readdatafromexcel("sheet1", 1,0);
		no.getorgnameexpected(exptorg+j.getrandomnumber());
		no.getSavebtn();
		Thread.sleep( 4000);
	}

}
