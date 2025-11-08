package Selday1;
//PARAMETER PASS
import org.openqa.selenium.chrome.ChromeDriver;

public class try2 {
	ChromeDriver d;
	//String s="https://www.google.com/";
	void A(String s ) throws InterruptedException {
	d = new ChromeDriver();
    d.get(s);
    d.manage().window().maximize();
    Thread.sleep(2000);
    d.close();
	}
	public static void main(String[] args) throws InterruptedException {
		try2 obj =new try2(); 
		obj.A("https://www.google.com/");
	}

}
