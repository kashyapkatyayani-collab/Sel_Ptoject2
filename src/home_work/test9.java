package home_work;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test9 {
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
      driver.findElement(By.xpath("//a[contains(text(),'Products')]")).click();
}


@Test(priority = 2)
void B()
{
	String s2 = driver.findElement(By.xpath("//h2[contains(text(),'All Products')]")).getText();
    //a[contains(text(),'Sell')]")
      System.out.println(s2);
      if(s2.equals("ALL PRODUCTS")) {
          System.out.println("Test case pass");
      }
      else {
          System.out.println("Test case fail");
      }
}
@Test(priority = 3)
void C()
{
	driver.findElement(By.id("search_product")).sendKeys("Tshirt");	
	driver.findElement(By.id("submit_search")).click();

String s3 = driver.findElement(By.xpath("//h2[contains(text(),'Searched Products')]")).getText();
//a[contains(text(),'Sell')]")
  System.out.println(s3);
  if(s3.equals("SEARCHED PRODUCTS")) {
      System.out.println("Test case pass");
  }
  else {
      System.out.println("Test case fail");
  }
}
}
//Verify all the products related to search are visible