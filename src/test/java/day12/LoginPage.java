package day12;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class LoginPage {

        WebDriver driver;
        // Constructor
        public LoginPage(WebDriver driver){
            this.driver = driver;
        }
        // Locators
        By username = By.id("user-name");
        By password = By.id("password");
        By loginBtn = By.id("login-button");
        // Actions
        public void enterUsername(String user){
            driver.findElement(username).sendKeys(user);
        }
        public void enterPassword(String pass){
            driver.findElement(password).sendKeys(pass);
        }

        public void clickLogin(){
            driver.findElement(loginBtn).click();
        }

        // Reusable method
        public void login(String user,String pass){
            enterUsername(user);
            enterPassword(pass);
            clickLogin();
        }
    }

