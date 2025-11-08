package home_work;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test5 {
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
}


@Test(priority = 2)
void B()
{
	driver.findElement(By.xpath("//a[contains(normalize-space(),'Signup / Login')]")).click();
	
   //String s1 = driver.findElement(By.xpath("//h2[contains(text(),'  New User Signup!')]")).getText();
	String s1 = driver.findElement(By.xpath("//h2[normalize-space()='New User Signup!']")).getText();
    System.out.println(s1);
    if(s1.equals("New User Signup!")) {
       System.out.println("Test case pass");
   }
  else {

	  System.out.println("Test case fail");
    }
}
@Test(priority = 3)
void C()
{
driver.findElement(By.name("name")).sendKeys("KAT");
driver.findElement(By.xpath("//input[@data-qa=\'signup-email\']")).sendKeys("kashyap.katyayani@gmail.com");
driver.findElement(By.xpath("//button[@data-qa=\'signup-button\']")).click();

//driver.findElement(By.id("my-radio-2")).click();
}
@Test(priority = 4)
void D()
{
	String s2 = driver.findElement(By.xpath("//p[contains(text(),'Email Address already exist')]")).getText();
    //a[contains(text(),'Sell')]")
      System.out.println(s2);
      if(s2.equals("Email Address already exist!")) {
          System.out.println("Test case pass");
      }
      else {
          System.out.println("Test case fail");
      }
}

}