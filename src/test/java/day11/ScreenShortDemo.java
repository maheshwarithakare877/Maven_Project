package day11;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class ScreenShortDemo {
    public static void main(String[] args) throws IOException {
        WebDriver driver =new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //1.Capture Full page screenshort
        File screenShort=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
       FileUtils.copyFile(screenShort,new File("D:\\MavenProject\\maven-project\\screenShort\\page.png"));
       System.out.println("ScreenShort Capture Successfully and saved!!");

       //2.Specific WebElement Capture screenShort
        WebElement logo=driver.findElement(By.xpath("//img[@class='logoClass']"));
        File elementScreenShort=logo.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(elementScreenShort,new File("D:\\MavenProject\\maven-project\\screenShort\\logoo.png"));
        System.out.println("Logo ScreenShort Capture Successfully");
    }
}
