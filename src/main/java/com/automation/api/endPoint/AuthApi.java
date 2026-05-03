package com.automation.api.endPoint;

import com.automation.api.client.ApiClient;
import com.automation.api.models.AuthRequest;
import com.automation.api.models.AuthResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIResponse;
import io.restassured.mapper.ObjectMapperDeserializationContext;
import io.restassured.mapper.ObjectMapperSerializationContext;

public class AuthApi {
    private final ApiClient apiClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public AuthApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public String getAuthToken() {
        try{
            AuthRequest authRequest = new AuthRequest("admin", "password123");
            APIResponse response = apiClient.post("/auth", authRequest);

            if (response.status() == 200) {
                AuthResponse authResponse = objectMapper.readValue(
                        response.text(), AuthResponse.class);
                return authResponse.getToken();
            } else {
                throw new RuntimeException("Auth failed with status : " + response.status());
            }
        }catch (Exception e) {
            throw new RuntimeException("Failed to get auth token", e);
        }
    }

}
