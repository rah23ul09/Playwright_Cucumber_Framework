package com.automation.api.client;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.options.RequestOptions;

import java.util.Map;

public class ApiClient {
    private final APIRequestContext requestContext;

    public ApiClient(APIRequestContext requestContext) {
        this.requestContext = requestContext;
    }

    public APIResponse post(String endPoint, Object body) {
        return requestContext.post(endPoint, RequestOptions.create()
                .setHeader("Content-Type", "application/json")
                .setData(body));
    }

    public APIResponse post(String endPoint, Object body, Map<String, String> headers) {
        RequestOptions options = RequestOptions.create()
                .setHeader("Content-Type", "application/json")
                .setData(body);

        headers.forEach(options :: setHeader);
        return requestContext.post(endPoint, options);
    }

    public APIResponse get(String endPoint) {
        return requestContext.get(endPoint);
    }

    public APIResponse get(String endPoint, Map<String, String> headers) {
        RequestOptions options = RequestOptions.create();
        headers.forEach(options :: setHeader);
        return requestContext.get(endPoint, options);
    }

    public String getResponseBody(APIResponse response) {
        return response.text();
    }

    public int getStatusCode(APIResponse response) {
        return response.status();
    }
}
