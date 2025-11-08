package home_work;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class reg {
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
	String s2 = driver.findElement(By.xpath("//b[contains(text(),'Enter Account Information')]")).getText();
    System.out.println(s2);
    if(s2.equals("ENTER ACCOUNT INFORMATION")) {
       System.out.println("Test case pass");
   }
  else {

	  System.out.println("Test case fail");
    }	
}



@Test(priority = 5)
void E()
{
driver.findElement(By.id("id_gender2")).click();
driver.findElement(By.xpath("//input[@type=\'password\']")).sendKeys("123");
//DOB remaing
driver.findElement(By.xpath("//input[@type=\'checkbox']")).click();
driver.findElement(By.id("optin")).click();
//driver.findElement(By.xpath("//button[@data-qa=\'signup-button\']")).click();



}
@Test(priority = 6)
void F()
{
driver.findElement(By.id("first_name")).sendKeys("Katyayani");
driver.findElement(By.id("last_name")).sendKeys("Kashyap");
driver.findElement(By.id("company")).sendKeys("XYZ");
driver.findElement(By.id("address1")).sendKeys("ABC");
driver.findElement(By.id("address2")).sendKeys("PQR");
WebElement web = driver.findElement(By.id("country"));
Select sel = new Select(web);
sel.selectByVisibleText("India");
driver.findElement(By.id("state")).sendKeys("Assam");
driver.findElement(By.id("city")).sendKeys("Guwahati");
driver.findElement(By.id("zipcode")).sendKeys("781036");
driver.findElement(By.id("mobile_number")).sendKeys("1023451231");


driver.findElement(By.xpath("//button[@type=\'submit\']")).click();


}

@Test(priority = 7)
void G()
{
	String s3 = driver.findElement(By.xpath("//b[contains(text(),'Account Created')]")).getText();
    System.out.println(s3);
    if(s3.equals("ACCOUNT CREATED!")) {
       System.out.println("Test case pass");
   }
  else {

	  System.out.println("Test case fail");
    }	

driver.findElement(By.xpath("//a[@class=\'btn btn-primary\']")).click();
}

@Test(priority = 8)
void H()
{
String s4 = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).getText();
System.out.println(s4);
if(s4.equals("Logged in as KAT")) {
   System.out.println("Logged in as KAT");
}
else {

  System.out.println("Test case fail");
}	
driver.findElement(By.xpath("//a[@href=\'/delete_account\']")).click();


String s5 = driver.findElement(By.xpath("//b[contains(text(),'Account Deleted')]")).getText();
System.out.println(s5);
if(s5.equals("ACCOUNT DELETED!")) {
   System.out.println("Test case pass");
}
else {

  System.out.println("Test case fail");
}	


driver.findElement(By.xpath("//a[@class=\'btn btn-primary\']")).click();

}
}

