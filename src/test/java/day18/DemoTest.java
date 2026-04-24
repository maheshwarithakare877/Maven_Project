package day18;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners({Listener.class, Report.class})
public class DemoTest {
    @Test
        public void test1() {
            System.out.println("Executing Test Case");
        }
    }

