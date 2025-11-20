package OnlineShopping;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class mobileShopping{
	
	@DataProvider (name= "Mobile")
	public Object[][] MobileName(){
		return new Object[][] {{"Iphone"}};
	}
	
	
	
	static long start;
	static WebDriver driver;
	@BeforeClass (groups="default")
	public static void browserLaunch()
{
	System.out.println("Browser Launch");
	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
	
	
}
	@AfterClass (groups="default")
	public static void browserQuit () 
	{
	System.out.println("'Quit");
	}
	@BeforeMethod(groups = "default")
	public void startTime() {
	    start = System.currentTimeMillis();
	    System.out.println("Before Method");
	}

	@AfterMethod(groups = "default")
	public void endTime() {
	    long end = System.currentTimeMillis();
	    System.out.println("Running time: " + (end - start) + " ms");
	}
	@Test( groups = "Regression")
	public void Login() {
	    System.out.println("Login");
	    driver.get("https://www.flipkart.com/");
	    driver.manage().window().maximize();
	    
	}

	@Test( dataProvider = "Mobile",groups = "default")
	public void Search(String name) 
	{
	    System.out.println("Search");
	    driver.findElement(By.className("Pke_EE")).sendKeys(name,Keys.ENTER);
	}

	@Test( groups = "Regression")
	public void Mobile() {
	    System.out.println("Mobile");
	}

	@Test(groups = "default")
	public void SomeOtherTest() {
	    
	}
}
	
