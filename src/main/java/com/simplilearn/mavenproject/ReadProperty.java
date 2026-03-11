package com.simplilearn.mavenproject;

import java.io.FileInputStream;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadProperty {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		 
		Properties p= new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\nischitha.dn\\eclipse-workspace\\mavenproject\\src\\main\\java\\com\\simplilearn\\mavenproject\\config.properties");
        p.load(fis);
       // System.out.println(p.getProperty("name"));
       
        System.setProperty("webdriver.chrome.driver","C:\\drivers\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	 String browser = p.getProperty("url");
    	 //System.out.println(browser);
        driver.get(browser);
	        
		 
		  
	}

}
