
package Selday3;


//locator using POLYMORPHISM-METHOD OVERLOADING, user define methods name are same 

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class try4 
{
//String base_url_webform= "https://www.selenium.dev/selenium/web/web-form.html";
WebDriver driver;
void A(String base_url_webform) throws InterruptedException 
{
	 driver = new ChromeDriver();
	  driver.get(base_url_webform); 
	  driver.manage().window().maximize();
	  Thread.sleep(3000);
}


	void A() throws InterruptedException 
		  {
		
			  driver.findElement(By.id("my-text-id")).sendKeys("Hello");
			  driver.findElement(By.name("my-password")).sendKeys("Hello1234");
			  driver.findElement(By.xpath("//textarea[@class='form-control']")).sendKeys("bdhbghjdgfds");
			  driver.findElement(By.linkText("Return to index")).click();
			  Thread.sleep(3000);
			  driver.navigate().back();	  
		  }  
public static void main(String[] args) throws InterruptedException {
	try4 obj =new try4();
	 // Call the one with URL first (to open browser)
	obj.A("https://www.selenium.dev/selenium/web/web-form.html");
	obj.A();
}
}