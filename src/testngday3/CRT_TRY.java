package testngday3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CRT_TRY {
WebDriver driver;
@Test
@Parameters({"browser"})
void A (String name)
{
	if(name.equals("Chrome")) 
	{
	driver= new ChromeDriver();
	}
	else if (name.equals("Edge"))
	{
		driver= new EdgeDriver();
	}
	else
	  {
	   System.out.println("Check Browser");
	  }
	driver.get("https://www.google.com/");

}

}
