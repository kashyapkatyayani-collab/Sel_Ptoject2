package Selday1;

import org.openqa.selenium.chrome.ChromeDriver;

public class task1 {

    void Open_Browser() throws InterruptedException {
        // Launch Chrome browser
        ChromeDriver driver = new ChromeDriver();

        // Open Google page
        driver.get("https://www.google.com/");

        // Maximize browser window
        driver.manage().window().maximize();

        // Wait for 3 seconds
        Thread.sleep(3000);

        // Close the browser
        driver.close();
    }

    public static void main(String[] args) throws InterruptedException {
        // Create object of class
        task1 obj = new task1();

        // Call method
        obj.Open_Browser();
    }
}

