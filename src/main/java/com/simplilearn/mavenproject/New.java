
package com.simplilearn.mavenproject;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.beust.jcommander.internal.Lists;

public class New {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\drivers\\chromedriver.exe");
        //ChromeDriverService service=new ChromeDriverService.Builder().withLogOutput(System.out).build();
         WebDriver driver = new ChromeDriver();
         driver.get("https://mathup.com/games/crossbit?mode=championship");
         driver.findElement(By.xpath("//div[@class='GamePreStart_btn__S9w8W btn ']")).click();
         Thread.sleep(2000);
         
         List<WebElement> list= driver.findElements(By.xpath("//div[@class='GamePostStart_value__zH0b9']"));
         Thread.sleep(3000);
         System.out.println(list.size());
         for(WebElement ele:list)
         {
        	 System.out.println(ele.getText());
        	 
         }
         
         
        
	}

}
