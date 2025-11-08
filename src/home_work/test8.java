package home_work;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test8 {
	WebDriver driver;
	//boolean status;

	@BeforeTest
	void Open_Browser() throws InterruptedException
	{
	    driver = new ChromeDriver();
	    driver.get("https://automationexercise.com/");
	    driver.manage().window().maximize();
	    Thread.sleep(3000);
	}

@Test(priority = 1)
void A()
{
	String s = driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
    //a[contains(text(),'Sell')]")
      System.out.println(s);
      if(s.equals("Home")) {
          System.out.println("Test case pass");
      }
      else {
          System.out.println("Test case fail");
      }
      driver.findElement(By.xpath("//a[contains(text(),'Products')]")).click();
}


@Test(priority = 2)
void B()
{
	String s2 = driver.findElement(By.xpath("//h2[contains(text(),'All Products')]")).getText();
    //a[contains(text(),'Sell')]")
      System.out.println(s2);
      if(s2.equals("ALL PRODUCTS")) {
          System.out.println("Test case pass");
      }
      else {
          System.out.println("Test case fail");
      }
      //The products list is visible (ASK SIR)
      
      driver.findElement(By.xpath("//a[contains(text(),'View Product')]")).click();
}


@Test(priority = 3)
void C()
{
	String s3 = driver.findElement(By.xpath("//h2[contains(text(),'Blue Top')]")).getText();
    //a[contains(text(),'Sell')]")
      System.out.println(s3);
      if(s3.equals("Blue Top")) {
          System.out.println("Test case pass");
      }
      else {
          System.out.println("Test case fail");
      }
      
      
      String s4 = driver.findElement(By.xpath("//p[contains(text(),'Category: Women > Tops')]")).getText();
      //a[contains(text(),'Sell')]")
        System.out.println(s4);
        if(s4.equals("Category: Women > Tops")) {
            System.out.println("Test case pass");
        }
        else {
            System.out.println("Test case fail");
        }
      
        
        
        String s6 = driver.findElement(By.xpath("//span[contains(text(),'Rs. 500')]")).getText();
        //a[contains(text(),'Sell')]")
          System.out.println(s6);
          if(s6.equals("Rs. 500")) {
              System.out.println("Test case pass");
          }
          else {
              System.out.println("Test case fail");
          }
          
          
        String s5 = driver.findElement(By.xpath("//p[contains(text(),' In Stock')]")).getText();
        //a[contains(text(),'Sell')]")
          System.out.println(s5);
          if(s5.equals("Availability: In Stock")) {
              System.out.println("Test case pass");
          }
          else {
              System.out.println("Test case fail");
          }
          
          
         
            
            
            String s7 = driver.findElement(By.xpath("//p[contains(text(),' New')]")).getText();
            //a[contains(text(),'Sell')]")
              System.out.println(s7);
              if(s7.equals("Condition: New")) {
                  System.out.println("Test case pass");
              }
              else {
                  System.out.println("Test case fail");
              }
              
              
              String s8 = driver.findElement(By.xpath("//p[contains(text(),' Polo')]")).getText();
              //a[contains(text(),'Sell')]")
                System.out.println(s8);
                if(s8.equals("Brand: Polo")) {
                    System.out.println("Test case pass");
                }
                else {
                    System.out.println("Test case fail");
                }
}
//ask sir 6,8
}