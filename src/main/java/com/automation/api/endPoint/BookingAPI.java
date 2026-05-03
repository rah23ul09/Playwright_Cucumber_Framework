package com.automation.api.endPoint;

import com.automation.api.client.ApiClient;
import com.automation.api.models.Booking;
import com.automation.api.models.BookingDates;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIResponse;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.it.Ma;

import java.util.List;
import java.util.Map;

public class BookingAPI {
    private final ApiClient apiClient;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final String authToken;

    public BookingAPI(ApiClient apiClient, String authToken){
        this.apiClient = apiClient;
        this.authToken = authToken;
    }

    public int createBooking(DataTable dataTable) {
        try{
            List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
            Map<String, String> bookingData = rows.get(0);

            // Create Booking Object
            BookingDates dates = new BookingDates(
                    bookingData.get("checkin"),
                    bookingData.get("checkout")
            );

            Booking booking = new Booking(
                    bookingData.get("firstname"),
                    bookingData.get("lastname"),
                    Integer.parseInt(bookingData.get("totalprice")),
                    Boolean.parseBoolean(bookingData.get("depositpaid")),
                    dates,
                    bookingData.get("additionalneeds")
            );

            APIResponse response = apiClient.post("/booking", booking,
                    Map.of("Cookie", "token=" +authToken));

            String responseBody = response.text();
            System.out.println("Booking Api response: " + responseBody);

            if (response.status() == 200 || response.status() == 201) {
                Map<String, Object> map = objectMapper.readValue(responseBody, Map.class);
                return (int) map.get("bookingid");
            }else {
                throw new RuntimeException("Booking creation failed. Status: " +response.status());
            }
        }catch (Exception e) {
            throw new RuntimeException("Error creating booking", e);
        }
    }
}
