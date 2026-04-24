package day11;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SampleTestNg {
    @Test
    public void demo()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://mvnrepository.com/artifact/org.testng/testng/7.12.0");
    }
}
