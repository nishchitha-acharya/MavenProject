package com.simplilearn.mavenproject;

import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class MouseMovement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\drivers\\chromedriver.exe");
        //ChromeDriverService service=new ChromeDriverService.Builder().withLogOutput(System.out).build();
         ChromeDriver driver = new ChromeDriver();
         driver.get("https://www.spicejet.com/");
         driver.manage().window().maximize();
         driver.manage().timeouts().pageLoadTimeout(40,TimeUnit.SECONDS);
         //Alert alert=driver.switchTo().alert();
         //System.out.println(alert.getText());
         //alert.accept();
         Actions action = new Actions(driver);
         action.moveToElement(driver.findElement(By.xpath("//div[.='SpiceClub']"))).build().perform();
         //driver.findElement(By.xpath("//div[.='SpiceClub']")).click();

	}

}
