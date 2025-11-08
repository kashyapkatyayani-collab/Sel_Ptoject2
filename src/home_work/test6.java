package home_work;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test6 {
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
      driver.findElement(By.xpath("//a[@href='/contact_us']")).click();
}


@Test(priority = 2)
void B()
{
	String s2 = driver.findElement(By.xpath("//h2[contains(text(),'Get In Touch')]")).getText();
    System.out.println(s2);
    if(s2.equals("GET IN TOUCH")) {
       System.out.println("Test case pass");
   }
  else {

	  System.out.println("Test case fail");
    }	
    
    driver.findElement(By.name("name")).sendKeys("Katyayani");
  //input[@data-qa='email']
    driver.findElement(By.xpath(" //input[@data-qa='email']")).sendKeys("kashyap.katyayani@gmail.com");
    driver.findElement(By.xpath(" //input[@data-qa='subject']")).sendKeys("XXX");
    driver.findElement(By.id("message")).sendKeys("automation");
   // driver.findElement(By.id("address1")).sendKeys("ABC");
}
@Test(priority = 3)
void C()
{
//String path = "location\\name";go to properties of the file
String path = "C:\\Users\\KATYAYANI\\OneDrive\\Desktop\\Picture1.jpg";
driver.findElement(By.name("upload_file")).sendKeys(path);
driver.findElement(By.xpath("//input[@type='submit']")).click();
//driver.findElement(By.name("OK")).click();
//we cant go to inspect if we Rt click on 'ok' .(ask sir)


//String s3 = driver.findElement(By.xpath("//div[contains(text(),'Success! Your details have been submitted successfully.')]")).getText();
//System.out.println(s3);
//if(s3.equals("Success! Your details have been submitted successfully.")) {
//   System.out.println("Test case pass");
//}
//else {
//
//  System.out.println("Test case fail");
//}
//driver.findElement(By.xpath("//a[@class='btn btn-success']")).click();
//String s4 = driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
//
//  System.out.println(s4);
//  if(s4.equals("Home")) {
//      System.out.println("Test case pass");
//  }
//  else {
//      System.out.println("Test case fail");
//  }
}
}