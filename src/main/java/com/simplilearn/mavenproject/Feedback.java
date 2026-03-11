package com.simplilearn.mavenproject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/**
 * Hello world!
 *
 */
public class Feedback 
{
    public static void main( String[] args ) throws InterruptedException
    {
        System.out.println( "Hello World!" );
        System.setProperty("webdriver.chrome.driver","C:\\drivers\\chromedriver.exe");
        //ChromeDriverService service=new ChromeDriverService.Builder().withLogOutput(System.out).build();
         ChromeDriver driver = new ChromeDriver();
         driver.get("https://nishcheckins.sandbox-engagedly.com/");
         
         driver.manage().window().maximize();
         String title=driver.getTitle();
         System.out.println(title);
         JavascriptExecutor js = (JavascriptExecutor)driver;  
         js.executeScript("window.scrollBy(0, 5000)");   
         //driver.navigate().refresh(); // reloading the page
         driver.findElement(By.name("user[user_name]")).sendKeys("kanan@karnab.com");
         driver.findElement(By.name("user[password]")).sendKeys("Welcome@123");
         //driver.findElement(By.name("user[password]")).clear(); //clear the text
//         driver.findElement(By.className("signin-btn")).click();
         //driver.wait(3000);
         Thread.sleep(4000);
         List<WebElement> lists= driver.findElements(By.xpath("//div[@class='_eng_page_content']"));
         
         System.out.println(lists.size());
         /*for(WebElement ele:lists)
         {
        	 System.out.println(ele.getText());
         }*/
         
         //driver.findElement(By.xpath("//a[@class='nav-link text-capitalize active']")).click();
         driver.findElement(By.xpath("//*[@id=\"_engMain\"]/div[2]/navigation-bar/nav/ul/li[3]/a")).click();
         WebElement feedbackBtn= driver.findElement(By.id("feedback-rf"));
         System.out.println("Request feedbck btn is present " +feedbackBtn.isDisplayed());
         System.out.println("Request feedbck btn is present " +feedbackBtn.isEnabled());
         driver.findElement(By.id("feedback-rf")).click();
        driver.findElement(By.className("select2-search__field")).sendKeys("Nishchitha narayana");
        // Select slct= new Select(null);
        Thread.sleep(3000);
        List<WebElement> lis = driver.findElements(By.xpath("//li[@class='select2-results__option select2-results__option--highlighted']//div/descendant::div[@class='select2-title']"));
        System.out.println(lis.size());
        for(int i=0;i<lis.size();i++)
        {
       	 System.out.println(lis.get(i).getText());
       	 lis.get(i).click();
        }
       // driver.findElement(By.xpath("//li[@role='treeitem']")).click();
        
       // Select dropdown = new Select(driver.findElement(By.className("select2-search__field")));  
      //  dropdown.selectByVisibleText("nishchitha narayana");  
         
         
         
         
    }
}
