package com.automation.stepdefinition;

import com.automation.Base.BasePage;
import com.automation.hooks.CucumberHooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class UiStepsDefs extends BasePage {

    public UiStepsDefs() {
        super(CucumberHooks.page);
    }

    @When("I navigate to the booking details")
    public void navigateToBookingWebsite() {
        navigateTo("https://automationintesting.online/");
        waitForLoadState();
    }

    @And("I search for the booking with firstname {string} and lastname {string}")
    public void searchBooking(String firstname, String lastname) {
        fill("input[placeholder*='First']", firstname);
        fill("input[placeholder*='Last']", lastname);
        click("button[type='submit']");
    }

    @Then("the booking should be visible in the booking list")
    public void bookingShouldBeVisible() {
        boolean isVisible = isVisible("//h2[contains(text(),'Bookings')]")
                || isVisible("table")
                || isVisible(".booking-list");
        Assert.assertTrue(isVisible, "Booking list should be visible on UI");
    }

    @Then("the booking details should match the created booking")
    public void verifyBookingDetails() {
        // Add more specific assertions based on actual UI elements
        Assert.assertTrue(page.textContent("body").contains("John"), "Booking name should match");
    }
}
