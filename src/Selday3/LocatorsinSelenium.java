package Selday3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Selday1.I;
public class LocatorsinSelenium implements I {


    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get(base_url_webform); 
        driver.manage().window().maximize();
        Thread.sleep(3000);

        // Locate by ID
       driver.findElement(By.id("my-text-id")).sendKeys("Hello");

        // Locate by Name
        driver.findElement(By.name("my-password")).sendKeys("Hello1234");

        // Locate by XPath
        driver.findElement(By.xpath("//textarea[@class='form-control']")).sendKeys("bdhbghjdgfds");
        driver.findElement(By.linkText("Return to index")).click();
        Thread.sleep(3000);
        driver.navigate().back();
        
        
       // driver.quit();
  }
}
