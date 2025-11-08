package Selday2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Selday1.I;

public class Day2 implements I {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get(baseurl);
        Thread.sleep(3000);

      driver.manage().window().maximize();
     String title = driver.getTitle();
        System.out.println(title);

      String curl = driver.getCurrentUrl();
        System.out.println(curl);

       String s = driver.getPageSource();
        System.out.println(s);
    }
}
