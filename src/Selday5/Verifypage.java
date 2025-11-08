//To verify page using String (.equals), xpath using contains and to take screenshot
package Selday5;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

import Selday1.I;

public class Verifypage implements I {

    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.get(base_url_webform);
        driver.manage().window().maximize();
        Thread.sleep(3000);

        String s = driver.findElement(By.xpath("//h1[contains(text(),'Web form')]")).getText();
      //a[contains(text(),'Sell')]")
        System.out.println(s);
        if(s.equals("Web form")) {
            System.out.println("Test case pass");
        }
        else {
            System.out.println("Test case fail");
        }
//screenshot
        File f = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(f, new File("C:\\Users\\KATYAYANI\\eclipse-workspace\\seleniumproject\\src\\Selday5\\image2.png"));
    }
}