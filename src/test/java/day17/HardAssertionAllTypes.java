package day17;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionAllTypes {

    @Test
    public void verifyAssertions() {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");

        String title = driver.getTitle();
        String expectedTitle = "Google";

        // assertEquals
        Assert.assertEquals(title, expectedTitle);
        System.out.println("assertEquals Passed");

        // assertNotEquals
        Assert.assertNotEquals(title, "Facebook");
        System.out.println("assertNotEquals Passed");

        // assertTrue
        Assert.assertTrue(driver.getCurrentUrl().contains("google"));
        System.out.println("assertTrue Passed");

        // assertFalse
        Assert.assertFalse(driver.getCurrentUrl().contains("yahoo"));
        System.out.println("assertFalse Passed");

        driver.quit();
    }
}

