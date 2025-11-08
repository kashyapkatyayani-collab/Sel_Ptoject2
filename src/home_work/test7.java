package home_work;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test7 {
	WebDriver driver;
	//boolean status;

	@BeforeTest
	void Open_Browser() throws InterruptedException
	{
	    driver = new ChromeDriver();
	    driver.get("https://automationexercise.com/");
	    driver.manage().window().maximize();
	    Thread.sleep(3000);
	}

@Test(priority = 1)
void A()
{
	String s = driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
    //a[contains(text(),'Sell')]")
      System.out.println(s);
      if(s.equals("Home")) {
          System.out.println("Test case pass");
      }
      else {
          System.out.println("Test case fail");
      }
      driver.findElement(By.xpath("//a[contains(text(),' Test Cases')]")).click();
}
@Test(priority = 2)
void B()
{
	String s1 = driver.findElement(By.xpath("//b[contains(text(),'Test Cases')]")).getText();
    //a[contains(text(),'Sell')]")
      System.out.println(s1);
      if(s1.equals("TEST CASES")) {
          System.out.println("Test case pass");
      }
      else {
          System.out.println("Test case fail");
      }
}
}