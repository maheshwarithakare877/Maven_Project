package day11;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.RecordingUtility;


public class ScreenRecord {



        public static void main(String[] args) throws Exception {

            // Start Recording
            RecordingUtility.startRecording();

            WebDriver driver = new ChromeDriver();

            driver.get("https://www.google.com");


            Thread.sleep(5000);

            driver.quit();

            // Stop Recording
            RecordingUtility.stopRecording();

            System.out.println("Recording Completed");
        }
    }
