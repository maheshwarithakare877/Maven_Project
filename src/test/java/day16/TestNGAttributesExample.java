package day16;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
public class TestNGAttributesExample {
    @DataProvider(name = "loginData")
        public Object[][] getData() {
            return new Object[][] {{"user1", "pass1"}, {"user2", "pass2"}
            };
        }
        // 1 priority ,2 description , 3 enabled ,4 groups , 5 timeOut
        @Test(priority = 1, description = "Login Test", enabled = true,
                groups = {"smoke"},  timeOut = 5000)
        public void loginTest() {
            System.out.println("Login Test Executed");
        }
        // 6 dependsOnMethods
        @Test(priority = 2, dependsOnMethods = "loginTest")
        public void dashboardTest() {
            System.out.println("Dashboard Test Executed");
        }
        // 7 dependsOnGroups
        @Test(priority = 3, groups = {"regression"}, dependsOnGroups = {"smoke"})
        public void profileTest() {
            System.out.println("Profile Test Executed");
        }
        // 8 dataProvider
        @Test(priority = 5, dataProvider = "loginData")
        public void loginWithMultipleData(String username, String password) {
            System.out.println("Username: " + username + " Password: " + password);
        }
    }

