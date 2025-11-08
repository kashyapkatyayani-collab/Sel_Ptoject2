package Selday1;

import org.openqa.selenium.chrome.ChromeDriver;

public class OpenPage {

	public static void main(String[] args) throws InterruptedException {
ChromeDriver driver = new ChromeDriver(); //ChromeDriver is the class name which we have imported from selenium
		//driver.get("chrome://newtab/");// url call, using get method
		driver.get("https://www.selenium.dev/");
driver.manage().window().maximize();//maximize the page
Thread.sleep(3000);//hold the page , declare throws
driver.close();//close the page
	}

}
