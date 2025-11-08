package Selday1;
//INHERITANCE(PARENT CHILD)
import org.openqa.selenium.chrome.ChromeDriver;
class P
{
	ChromeDriver d;
	void A()
	{
		String s="https://www.google.com/";
	
	}	
}
public class try3 extends P {
	void B () throws InterruptedException
	{
		d = new ChromeDriver();
	    d.get("https://www.google.com/");
	    d.manage().window().maximize();
	    Thread.sleep(2000);
	    d.close();	
	}
	public static void main(String[] args) throws InterruptedException {
		try3 obj =new try3(); 
		obj.B();
	}

}