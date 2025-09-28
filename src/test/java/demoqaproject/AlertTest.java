package demoqaproject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class AlertTest extends BaseTest {

	@Test
	public void confirmalert(Object ok) {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10))	;
	WebElement clickme3=driver.findElement(By.id("//button[@id='confirmButton']"));
	clickme3.click();
	driver.switchTo().alert().dismiss();
	
	}

@Test
public void promptalert(Object alert, Object sajitha) {
	
WebElement clickme4=driver.findElement(By.id("//button[@id='promtButton']"));

clickme4.click();
driver.switchTo().alert();
System.out.println("prompt Alert Text");

driver.switchTo().alert().accept();
 



}	
	
}