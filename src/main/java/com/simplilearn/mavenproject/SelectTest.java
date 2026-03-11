package com.simplilearn.mavenproject;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\drivers\\chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://team-checkins.mastmojo.com/");
        driver.manage().window().maximize();
        driver.findElement(By.name("user[user_name]")).sendKeys("chababbage@teamyogi.com");
        driver.findElement(By.name("user[password]")).sendKeys("Welcome@123");
        driver.findElement(By.className("signin-btn")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"adminSettings\"]/a/div[1]")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"team-checkin\"]/a")).click();
        driver.findElement(By.xpath("//*[@id='starts-on-date']/div/input[@class='input pointer']")).click();
        
        
        
	}

}
