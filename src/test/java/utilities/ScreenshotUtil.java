package utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class ScreenshotUtil {

    public static void takeScreenshot(String scenarioName) {

        WebDriver driver = DriverFactory.getDriver();
        TakesScreenshot ts = (TakesScreenshot) driver;

        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("target/screenshots/" + scenarioName + ".png");

        try {
            Files.createParentDirs(dest);
            Files.copy(src, dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
