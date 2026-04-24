package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {
    public static void main(String[] args) {
        WebDriver driver =new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        //By Id(#)
        driver.findElement(By.cssSelector("#dropdown-class-example")).click();
        //By Class(.)
       // driver.findElement(By.cssSelector(".cen-right-align")).click();
    }
}
