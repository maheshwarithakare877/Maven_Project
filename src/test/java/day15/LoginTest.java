package day15;
import org.testng.annotations.*;

public class LoginTest {

    @BeforeTest
    public void openBrowser() {
        System.out.println("Open Browser and Launch URL");
    }

    @BeforeMethod
    public void login() {
        System.out.println("Login to Application");
    }

    @Test
    public void verifyDashboard() {
        System.out.println("Verify Dashboard");
    }

    @Test
    public void verifyProfile() {
        System.out.println("Verify Profile Page");
    }

    @AfterMethod
    public void logout() {
        System.out.println("Logout from Application");
    }

    @AfterTest
    public void closeBrowser() {
        System.out.println("Close Browser");
    }
}

