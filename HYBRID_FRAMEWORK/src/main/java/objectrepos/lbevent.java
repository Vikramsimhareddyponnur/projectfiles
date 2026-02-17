package objectrepos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import generic_utility.webdriverutility;

public class lbevent  {
	
	
		
		public WebDriver driver=null;
			WebElement d = driver.findElement(By.xpath("//*[@id='endhr']"));
			Select s=new Select(d);
			s.selectByVisibleText("11");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			WebElement d1 = driver.findElement(By.xpath("//*[@id='endmin']"));
			Select s1=new Select(d1);
			s.selectByVisibleText("45");
			driver.findElement(By.xpath("(//*[@src='themes/softed/images/btnL3Calendar.gif'])[2]")).click();
			WebElement d2 = driver.findElement(By.xpath("//*[@class='day']"));
			Select s2=new Select(d2);
			s2.selectByVisibleText("8");
			
		}
		
	}

}
