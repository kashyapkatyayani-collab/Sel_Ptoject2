package testngday2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Indexpage {
	WebDriver driver;
	boolean status;

	@BeforeTest
	void Open_Browser() throws InterruptedException
	{
	    driver = new ChromeDriver();
	    driver.get("https://automationexercise.com/");
	    driver.manage().window().maximize();
	    Thread.sleep(3000);
	}

	@Test(priority = 1, description = "i want to verify page")
	void Verify_Page()
	{
	    status = driver.getPageSource().contains("Products");
	    System.out.println(status);
	    
	    if(status==true)
	    {
	        System.out.println("Test case pass");
	    }
	    else
	    {
	        System.out.println("Test case fail");
	    }
	}

	//a[contains(text(),' Products')]
	//a[contains(text(),' Home')]
	@Test(priority = 2, description = "click on Product page", enabled = true)
	void click_Prod()
	{
	    driver.findElement(By.xpath("//a[contains(text(),' Products')]")).click();
	}
	@AfterTest
	void Close_page()
	{
		driver.quit();
	}
}
