package day11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;

public class DemoTest
{
    public static void main(String[] args) {
        WebDriver driver =new ChromeDriver();
        //Generic usage
        EventFiringDecorator<WebDriver>decorator= new EventFiringDecorator<>(new MyListener());
        WebDriver decoratedWebdriver= decorator.decorate(driver);
        try {
            decoratedWebdriver.get("https://rahulshettyacademy.com/AutomationPractice/");
           WebElement radio1Button= decoratedWebdriver.findElement(By.xpath("//input[@value='radio1']"));
            radio1Button.click();
           // decoratedWebdriver.quit();
        } catch (Exception e)
         {
            throw new RuntimeException(e);
        }
    }
}
