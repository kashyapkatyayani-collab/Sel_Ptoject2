package Selday1;

import org.openqa.selenium.chrome.ChromeDriver;

public class try1 {
	ChromeDriver d;
	String s="https://www.google.com/";
	void A() throws InterruptedException {
	d = new ChromeDriver();
    d.get(s);
    d.manage().window().maximize();
    Thread.sleep(2000);
    d.close();
	}
	public static void main(String[] args) throws InterruptedException {
		try1 obj =new try1(); 
		obj.A();
	}

}
