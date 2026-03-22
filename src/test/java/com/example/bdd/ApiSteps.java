package com.example.bdd;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ApiSteps {
    private String baseUrl;
    private HttpResponse<String> response;

    @Given("the API base URL is {string}")
    public void the_api_base_url_is(String url) {
        baseUrl = url;
    }

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String endpoint) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + endpoint))
                .GET()
                .build();
        response = client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    @Then("the response status should be {int}")
    public void the_response_status_should_be(int status) {
        assertEquals(status, response.statusCode());
    }

    @And("the response should contain {string}")
    public void the_response_should_contain(String content) {
        assertTrue(response.body().contains(content));
    }
}
