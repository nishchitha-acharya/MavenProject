package com.simplilearn.mavenproject;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\drivers\\chromedriver.exe");
        //ChromeDriverService service=new ChromeDriverService.Builder().withLogOutput(System.out).build();
        ChromeDriver driver = new ChromeDriver();
      
         driver.get("https://nishcheckins.sandbox-engagedly.com/");
         driver.findElement(By.name("user[user_name]")).sendKeys("kanan@karnab.com");
         driver.findElement(By.name("user[password]")).sendKeys("Welcome@123");
         //driver.findElement(By.name("user[password]")).clear(); //clear the text
         driver.findElement(By.className("signin-btn")).click();
         driver.manage().window().maximize();
         //explicit wait until specific element is present
         Thread.sleep(4000);
         
         //WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
         driver.findElement(By.xpath("//div[@class='_eng-sidebarIcon-left bubble-icon-settings-1']")).click();
         driver.findElement(By.xpath("//a[contains(text(),\"User Management\")]")).click();
    //     wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"_engMain\"]/div[2]/navigation-bar/nav/ul/li[3]/a")));
    //     driver.findElement(By.xpath("//*[@id=\"_engMain\"]/div[2]/navigation-bar/nav/ul/li[3]/a")).click();
     //   System.out.println( driver.getTitle());
	}

}
