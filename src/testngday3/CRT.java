package testngday3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CRT {
 WebDriver driver; //global | predefine interface
 @Test
 @Parameters({"browser"})
 void Open_Browser(String name)
 {
  System.out.println(name);
  if(name.equalsIgnoreCase("chrome"))
  {
   driver = new ChromeDriver();
  }
  else if(name.equalsIgnoreCase("edge"))
  {
   driver = new EdgeDriver();
  }
  else
  {
   System.out.println("Check Browser");
  }
  driver.get("https://www.google.com/");
 }
}