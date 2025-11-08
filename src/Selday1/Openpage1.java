package Selday1;

import org.openqa.selenium.edge.EdgeDriver;

public class Openpage1 {

	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();
        driver.get("https://www.facebook.com/login.php/");
	}

}
