//locator using inheritance (user define methods name are different,parent child concept is used)
package Selday3; 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

 class p 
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
class try2 extends p{
	void B() throws InterruptedException 
		  {
			  driver.findElement(By.id("my-text-id")).sendKeys("Hello");
			  driver.findElement(By.name("my-password")).sendKeys("Hello1234");
			  driver.findElement(By.xpath("//textarea[@class='form-control']")).sendKeys("bdhbghjdgfds");
			  driver.findElement(By.linkText("Return to index")).click();
			  Thread.sleep(3000);
			  driver.navigate().back();	  
		  }  
  public static void main(String[] args) throws InterruptedException {
	try2 obj =new try2();
	//call both methods
	obj.A();
	obj.B();
      
}
}
