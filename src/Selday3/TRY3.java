package Selday3;


//locator using POLYMORPHISM-METHOD OVERRIDING (user define methods name are same, parent child concept is used with super keyword)

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class par 
{
String base_url_webform= "https://www.selenium.dev/selenium/web/web-form.html";
WebDriver driver;
void A() throws InterruptedException 
{
	 driver = new ChromeDriver();
	  driver.get(base_url_webform); 
	  driver.manage().window().maximize();
	  Thread.sleep(3000);
}
}
class TRY3 extends par{
	void A() throws InterruptedException 
		  {
		super.A();
		// A();// Before using driver, first call method A() from parent, new concept (ask sir) 
			  driver.findElement(By.id("my-text-id")).sendKeys("Hello");
			  driver.findElement(By.name("my-password")).sendKeys("Hello1234");
			  driver.findElement(By.xpath("//textarea[@class='form-control']")).sendKeys("bdhbghjdgfds");
			  driver.findElement(By.linkText("Return to index")).click();
			  Thread.sleep(3000);
			  driver.navigate().back();	  
		  }  
public static void main(String[] args) throws InterruptedException {
	TRY3 obj =new TRY3();
	obj.A();
    
}
}