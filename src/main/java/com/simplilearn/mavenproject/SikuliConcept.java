package com.simplilearn.mavenproject;


import org.openqa.selenium.chrome.ChromeDriver;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;


public class SikuliConcept {

	public static void main(String[] args) throws FindFailed, InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\drivers\\chromedriver.exe");
        //ChromeDriverService service=new ChromeDriverService.Builder().withLogOutput(System.out).build();
         ChromeDriver driver = new ChromeDriver();
         driver.get("https://www.youtube.com/watch?v=OtQAMoXYqes&list=PLFGoYjJG_fqo4oVsa6l_V-_7-tzBnlulT&index=23");
         driver.manage().window().maximize();
         Thread.sleep(2000);
         Screen s = new Screen();
         Pattern p = new Pattern("YT_image.png");
         s.wait(p,4000);
         s.click();
         
         

	}

}
