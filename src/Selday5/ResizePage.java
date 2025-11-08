//To check the 'web form' is present or not using boolean (true /false)hence using == ; and dimension change; contains used
package Selday5;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Selday1.I;

public class ResizePage implements I 
{
    public static void main(String[] args) throws InterruptedException 
    {
        WebDriver driver = new ChromeDriver();
        driver.get(base_url_webform);
        driver.manage().window().maximize();
        Thread.sleep(3000);

        //Dimension dim = new Dimension(300, 600);
         //driver.manage().window().setSize(dim);

       boolean b = driver.getPageSource().contains("Web form");
        System.out.println(b);

        if (b == true)
        {
        	System.out.println("Test case pass ");
        }
        else
        {
            System.out.println("Test case fail");
        }
   }
}

