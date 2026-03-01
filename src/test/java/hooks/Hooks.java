package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import utilities.ConfigReader;
import utilities.DriverFactory;
import utilities.ScreenshotUtil;


public class Hooks {

    WebDriver driver;

    @Before
    public void before(Scenario scenario) {

        ChromeOptions opt = new ChromeOptions();
        opt.addArguments("--start-maximized");
        opt.addArguments("--disable-notifications");

        WebDriver driver = new ChromeDriver(opt);
        driver.manage().deleteAllCookies();

        driver.manage().timeouts().pageLoadTimeout(
                java.time.Duration.ofSeconds(60));

        DriverFactory.setDriver(driver);

        driver.get(ConfigReader.getUrl());

        System.out.println("Scenario Name: " + scenario.getName());
    }

    }
