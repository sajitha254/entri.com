package demoqaproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseTest {
	
public static WebDriver driver;	
@Parameters("browser")
@BeforeTest
public static   void launchBrowser(String browser) {
	if(browser.equalsIgnoreCase("chrome")) {
	
	driver=new ChromeDriver();
	} else if(browser.equalsIgnoreCase("edge")) {
		driver=new EdgeDriver();
	} else if (browser.equalsIgnoreCase("firefox")) {
		driver=new FirefoxDriver();
	} else {throw new IllegalArgumentException("Browser not supportd: " +browser);

	}	
	driver.get("https://demoqa.com/");
	driver.manage().window().maximize();
	System.out.println("browser launched And Demoqa site is opened");
}

@AfterTest
public void quitBrowser() {
	driver.quit();
}	
	
}