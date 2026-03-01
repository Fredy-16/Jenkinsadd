package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageexe.BookingPageExe;
import io.cucumber.java.en.Given;

public class BookingSteps {

    BookingPageExe bookingPageExe = new BookingPageExe();

    @Given("user is on CheapAir home page")
    public void user_is_on_cheapair_home_page() {
        System.out.println("User is on CheapAir home page");
    }

    @When("user books flight from {string} to {string}")
    public void user_books_flight_from_to(String source, String destination) {
        bookingPageExe.enterSourceAndDestination(source, destination);
    }

    @And("selects depart and return dates")
    public void selects_depart_and_return_dates() {
        bookingPageExe.selectDepartAndReturnDates();
    }

    @Then("available flights should be displayed")
    public void available_flights_should_be_displayed() {
        bookingPageExe.verifyFlightResults();
    }
}
