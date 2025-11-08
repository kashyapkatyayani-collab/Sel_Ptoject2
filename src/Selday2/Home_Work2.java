package Selday2;
//navigate method
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Selday1.I_new;//import because it is in the different package

//import Selday2.I_new;

public class Home_Work2 implements I_new {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.navigate().to(baseurl1);
        driver.manage().window().maximize();
        Thread.sleep(3000);

        driver.navigate().back();
        Thread.sleep(3000);

        driver.navigate().forward();
        Thread.sleep(3000);

        driver.navigate().refresh();
        Thread.sleep(3000);
    }
}
