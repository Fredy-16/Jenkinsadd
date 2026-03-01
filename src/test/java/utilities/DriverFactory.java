package utilities;

import org.openqa.selenium.WebDriver;

public class DriverFactory {

    private static WebDriver driver;

    public static void setDriver(WebDriver driverRef) {
        driver = driverRef;
    }

    public static WebDriver getDriver() {
        return driver;
    }
}
