package testngday1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Selday1.I;
public class A implements I {
@Test

void Open_Browser() throws InterruptedException
{
	WebDriver driver = new ChromeDriver();
	driver.get(base_url_webform);
    //driver.get("https://www.selenium.dev/selenium/web/web-form.html"); 
    driver.manage().window().maximize();
    Thread.sleep(3000);
    
	//System.out.println("Hello");
}

}
