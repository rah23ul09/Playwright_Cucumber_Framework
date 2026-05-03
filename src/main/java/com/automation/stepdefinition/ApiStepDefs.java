package com.automation.stepdefinition;

import com.automation.api.client.ApiClient;
import com.automation.api.endPoint.AuthApi;
import com.automation.api.endPoint.BookingAPI;
import com.automation.hooks.CucumberHooks;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;


public class ApiStepDefs {
    private ApiClient apiClient;
    private AuthApi authApi;
    private BookingAPI bookingAPI;
    private String authToken;
    private int bookingId;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Given("I have valid authentication token")
    public void iHaveValidAuthenticationToken() {
        apiClient = new ApiClient(CucumberHooks.apiRequestContext);
        authApi = new AuthApi(apiClient);
        authToken = authApi.getAuthToken();
        Assert.assertNotNull(authToken, "Auth token should not be null");
        System.out.println("Auth token received: " +authToken);
    }

    @When("I create a new booking using API with following details")
    public void createBookingViaApi(DataTable dataTable) {
        bookingAPI = new BookingAPI(apiClient, authToken);
        bookingId = bookingAPI.createBooking(dataTable);

        Assert.assertTrue(bookingId > 0, "Booking Id should be greater than 0");
        System.out.println("Booking created with ID : " + bookingId);
    }

    @Then("the booking should be created successfully with status code {int}")
    public void bookingCreatedSuccessfully(int statusCode) {
        Assert.assertTrue(bookingId > 0, "Booking creation failed - Invalid booking ID");
    }

    @Then("I should get a valid booking id")
    public void iShouldGetValidBookingId() {
        Assert.assertTrue(bookingId > 0, "Valid booking ID not received");
    }
}
