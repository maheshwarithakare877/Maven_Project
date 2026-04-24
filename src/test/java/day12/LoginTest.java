package day12;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import day12.LoginPage;
public class LoginTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com");

        driver.manage().window().maximize();

        LoginPage lp = new LoginPage(driver);

        lp.login("standard_user","secret_sauce");

        System.out.println("Login Test Executed Successfully");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        //driver.quit();
    }
}
