package Selday4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import Selday1.I;

class P implements I 
{
    WebDriver driver;
   // String base_url_webform = "https://www.selenium.dev/selenium/web/web-form.html";

    public void Open_Browser() throws InterruptedException 
    {
        driver = new ChromeDriver();
        driver.get(base_url_webform);
        driver.manage().window().maximize();
        Thread.sleep(3000);
    }
}

public class Webform extends P 
{
    // Dropdown method
    void Dropdown() 
    {
        WebElement we1 = driver.findElement(By.name("my-select"));
        Select sel = new Select(we1);
        
        sel.selectByVisibleText("One");
        
    }

    // File upload and submit method
    void Browes() 
    {
    	//String path = "location\\name";go to properties of the file
        String path = "C:\\Users\\KATYAYANI\\OneDrive\\Desktop\\Screenshot 2025-10-06 212159.png";
        driver.findElement(By.name("my-file")).sendKeys(path);
        driver.findElement(By.id("my-radio-2")).click();
        
        //ask sir
       // driver.findElement(By.xpath("//label[@class='form-check-label w-100']")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        
    }

    // Main method
    public static void main(String[] args) throws InterruptedException 
    {
        Webform obj = new Webform();
        obj.Open_Browser();
        obj.Dropdown();
        obj.Browes();
    }
}