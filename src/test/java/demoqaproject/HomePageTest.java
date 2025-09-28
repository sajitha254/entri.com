
	
	
	
	package demoqaproject;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
public class HomePageTest extends BaseTest {
	
@Test
	public void homepagetest() {
		WebElement elementsField=driver.findElement(By.xpath("//div[@class='header-text'and text()='Elements']"));
		elementsField.click();
		WebElement textboxField=driver.findElement(By.xpath("//span[text()='Text Box']"));
		textboxField.click();
		WebElement fullname=driver.findElement(By.xpath("//input[@id='userName']"));
		fullname.sendKeys("Sajitha");
		WebElement emailField=driver.findElement(By.xpath("//input[@id='userEmail']"));
		emailField.sendKeys("sajithasreesaji@gmail.com");
		WebElement currentaddressField=driver.findElement(By.xpath("//textarea[@Id='currentAddress']"));
		currentaddressField.sendKeys("|pattermadthil house kanjiramukku. kanjiramukku post.679584,pin.");
		WebElement permenantaddressField=driver.findElement(By.xpath("//textarea[@Id='permanentAddress']"));
		permenantaddressField.sendKeys("pattermadathilhouse kanjiramukku");
		WebElement submitField=driver.findElement(By.xpath("//button[@id='submit']"));
		
		submitField.click();
}
		@Test
		public void checkbox() {
			
	WebElement checkboxField=driver.findElement(By.xpath("//span[text()='Check Box']"));
	checkboxField.click();
	WebElement homeField=driver.findElement(By.xpath("//span[text()='Home']"));
	homeField.click();
		}
		
		@Test
public void alertframewindows()	{
	
	WebElement BrowserwindowsField=driver.findElement(By.xpath("//h1[text()='Browser Windows']"));
	BrowserwindowsField.click();
	WebElement NewTabField=driver.findElement(By.id("//button[@id='tabButton']"));
	NewTabField.click();
	WebElement NewWindowField=driver.findElement(By.id("//button[@id='windowButton']"));
	NewWindowField.click();
		}
		@Test
	public void simplealerts() {
			
		WebElement clickme1=driver.findElement(By.id("//button[@id='alertButton']"));
		clickme1.click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
		System.out.println("Simble Alert Text");
		driver.switchTo().alert().accept();
		}
		@Test
		public void timeralerts() {
			WebElement clickme2=driver.findElement(By.id("//button[@id='timerAlertButton']"));
			clickme2.click();
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
			wait.until(ExpectedConditions.alertIsPresent());
			System.out.println("Timer Alert Text");
			driver.switchTo().alert().accept();
			
		}
		
}