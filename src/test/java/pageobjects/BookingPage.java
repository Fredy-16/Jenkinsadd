package pageobjects;

import org.openqa.selenium.By;

public class BookingPage {

    public By fromCity =
        By.xpath("(//input[@type='text'])[1]");

    public By toCity =
            By.xpath("//input[@id='fs_destCity_0']");

    public By departDate =
        By.xpath("//input[contains(@aria-label,'Depart')]");

    public By returnDate =
        By.xpath("//input[contains(@aria-label,'Return')]");

    public By searchBtn =
        By.xpath("//button[contains(text(),'Search Flights')]");
}
