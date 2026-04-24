package day17;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionAllTypes {

    @Test
    public void verifySoftAssertions() {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");

        SoftAssert soft = new SoftAssert();

        String title = driver.getTitle();
         String expectedTitel ="Google";

        // assertEquals
        soft.assertEquals(title,expectedTitel);
        System.out.println("Soft assertEquals");

        // assertNotEquals
        soft.assertNotEquals(title, "Facebook");
        System.out.println("Soft assertNotEquals");

        // assertTrue
        soft.assertTrue(driver.getCurrentUrl().contains("google"));
        System.out.println("Soft assertTrue");

        // assertFalse
        soft.assertFalse(driver.getCurrentUrl().contains("yahoo"));
        System.out.println("Soft assertFalse");
        driver.quit();

        // Important for Soft Assertion
        soft.assertAll();
    }
}
