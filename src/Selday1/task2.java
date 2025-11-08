package Selday1;

import org.openqa.selenium.chrome.ChromeDriver;

public class task2 {
	ChromeDriver driver;//GLOBALLY DEFINE THE CHROMEDRIVER like (int a)
	String baseurl= "https://www.google.com/";
    void Open_Browser() throws InterruptedException {
        // Launch Chrome browser
        driver = new ChromeDriver();

        // Open Google page
        driver.get(baseurl);

        // Maximize browser window
        driver.manage().window().maximize();

        // Wait for 3 seconds
        Thread.sleep(3000);

        // Close the browser
        driver.close();
    }

    public static void main(String[] args) throws InterruptedException {
        // Create object of class
        task2 obj = new task2();

        // Call method
        obj.Open_Browser();
    }
}
