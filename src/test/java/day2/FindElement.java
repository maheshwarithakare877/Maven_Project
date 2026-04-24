package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//Locator
public class FindElement {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        driver.findElement(By.name("radioButton")).click();
       WebElement d= driver.findElement(By.id("autocomplete"));
       d.click();
       d.sendKeys("asdfgg");
       String tag=driver.findElement(By.name("dropdown-class-example")).getTagName();
       System.out.println("Tag name :"+tag);



       Thread.sleep(200);


       // driver.quit();

    }
}
