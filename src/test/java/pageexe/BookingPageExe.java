package pageexe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageobjects.BookingPage;
import utilities.DriverFactory;

public class BookingPageExe {

    BookingPage page = new BookingPage();

    public void enterSourceAndDestination(String source, String destination) {

        WebDriver driver = DriverFactory.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement fromInput =
            wait.until(ExpectedConditions.elementToBeClickable(page.fromCity));
        fromInput.click();
        fromInput.sendKeys(Keys.CONTROL + "a");
        fromInput.sendKeys(Keys.DELETE);
        fromInput.sendKeys(source);
        fromInput.sendKeys(Keys.ENTER);

        WebElement toInput =
            wait.until(ExpectedConditions.elementToBeClickable(page.toCity));
        toInput.sendKeys(destination);
        toInput.sendKeys(Keys.ENTER);
    }

    public void selectDepartAndReturnDates() {

        WebDriver driver = DriverFactory.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.elementToBeClickable(page.departDate))
            .click();
        driver.findElement(By.xpath("//button[not(@disabled)]")).click();

        wait.until(ExpectedConditions.elementToBeClickable(page.returnDate))
            .click();
        driver.findElement(By.xpath("//button[not(@disabled)]")).click();

        wait.until(ExpectedConditions.elementToBeClickable(page.searchBtn))
            .click();
    }

    public void verifyFlightResults() {

        WebDriver driver = DriverFactory.getDriver();
        String url = driver.getCurrentUrl();
        System.out.println("Current URL: " + url);

    }
}
