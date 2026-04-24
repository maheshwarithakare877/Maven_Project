package day14;
import org.testng.annotations.Test;
public class GroupExample {
    @Test(groups="smoke")
    public void loginTest() {
        System.out.println("Login Test Executed");
    }

    @Test(groups="regression")
    public void paymentTest() {
        System.out.println("Payment Test Executed");
    }

    @Test(groups="smoke")
    public void searchTest() {
        System.out.println("Search Test Executed");
    }
}

