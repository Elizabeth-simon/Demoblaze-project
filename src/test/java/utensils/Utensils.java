package utensils;

import java.io.File;

import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;

public class Utensils {

    
    private static final String SCREENSHOT_PATH =
            "C:\\Users\\bency\\OneDrive\\Pictures\\Screenshots\\";

    
    public static String takePageScreenshot(WebDriver driver, String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String path = SCREENSHOT_PATH + testName + ".png";
            FileHandler.copy(src, new File(path));
            return path;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    
    public static String takeElementScreenshot(WebElement element, String testName) {
        try {
            File src = element.getScreenshotAs(OutputType.FILE);
            String path = SCREENSHOT_PATH + testName + "_element.png";
            FileHandler.copy(src, new File(path));
            return path;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
