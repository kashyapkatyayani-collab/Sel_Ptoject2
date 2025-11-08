package home_work;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test3 {
	WebDriver driver;
	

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
}


@Test(priority = 2)
void B()
{
	driver.findElement(By.xpath("//a[contains(normalize-space(),'Signup / Login')]")).click();
	String s1 = driver.findElement(By.xpath("//h2[normalize-space()='Login to your account']")).getText();
    System.out.println(s1);
    if(s1.equals("Login to your account")) {
       System.out.println("Test case pass");
   }
  else {

	  System.out.println("Test case fail");
    }
    
    
    driver.findElement(By.xpath("//input[@data-qa=\'login-email\']")).sendKeys("ka.katyayani@gmail.com");
    driver.findElement(By.xpath("//input[@data-qa=\'login-password\']")).sendKeys("12345");
    driver.findElement(By.xpath("//button[@data-qa=\'login-button\']")).click();
}

@Test(priority = 3)
void C()
{
	String s = driver.findElement(By.xpath("//p[contains(text(),'Your email or password is incorrect!')]")).getText();
    //a[contains(text(),'Sell')]")
      System.out.println(s);
      if(s.equals("Your email or password is incorrect!")) {
          System.out.println("Test case pass");
      }
      else {
          System.out.println("Test case fail");
      }
}
}