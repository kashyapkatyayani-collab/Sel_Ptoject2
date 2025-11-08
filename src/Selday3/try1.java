//user define method for locators
package Selday3; 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class try1 
{
String base_url_webform= "https://www.selenium.dev/selenium/web/web-form.html";

void A() throws InterruptedException {
	WebDriver driver = new ChromeDriver();
    driver.get(base_url_webform); 
    driver.manage().window().maximize();
    Thread.sleep(3000);

    driver.findElement(By.id("my-text-id")).sendKeys("Hello");
    driver.findElement(By.name("my-password")).sendKeys("Hello1234");
    driver.findElement(By.xpath("//textarea[@class='form-control']")).sendKeys("bdhbghjdgfds");
    driver.findElement(By.linkText("Return to index")).click();
    Thread.sleep(3000);
    driver.navigate().back();	
	
}

    public static void main(String[] args) throws InterruptedException {
        try1 obj =new try1();
    	obj.A();
       
  }
}
