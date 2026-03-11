package com.simplilearn.mavenproject;

//import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingPopup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\drivers\\chromedriver.exe");
        
         ChromeDriver driver = new ChromeDriver();
         //alert
         /* driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
         driver.findElement(By.className("signinbtn")).click();
         Alert alert =driver.switchTo().alert();
         System.out.println(alert.getText());
         String text="Please enter a valid user name";
         if(text.equals("Please enter a valid user name"))
         {
         System.out.print("text is correct");
         }
         alert.dismiss();   */
         //file upload
         driver.get("https://html.com/input-type-file/");
 		driver.findElement(By.id("fileupload")).sendKeys("C:\\Users\\nischitha.dn\\Downloads\\7cj3eq2u.png");

	}

}
