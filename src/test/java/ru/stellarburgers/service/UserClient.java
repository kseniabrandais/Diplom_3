package ru.stellarburgers.service;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.stellarburgers.model.User;
import ru.stellarburgers.model.UserLoginData;

import static io.restassured.RestAssured.given;

public class UserClient {

    private static final String CREATE_ENDPOINT = "/api/auth/register";
    private static final String LOGIN_ENDPOINT = "/api/auth/login";
    private static final String DELETE_ENDPOINT = "/api/auth/user";

    @Step("Send POST request to create user")
    public Response create(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(CREATE_ENDPOINT);
    }

    @Step("Send POST request to login user")
    public Response login(UserLoginData userData) {
        return given()
                .header("Content-type", "application/json")
                .body(userData)
                .when()
                .post(LOGIN_ENDPOINT);
    }

    @Step("Send DELETE request to delete user")
    public Response delete(String accessToken) {
        if (accessToken == null || accessToken.isEmpty()) {
            throw new IllegalArgumentException("Access token was not created");
        }
        String cleanToken = accessToken;
        if (accessToken.startsWith("Bearer ")) {
            cleanToken = accessToken.substring(7);
        }
        return given()
                .header("Content-type", "application/json")
                .header("Authorization", "Bearer " + cleanToken)
                .when()
                .delete(DELETE_ENDPOINT);
    }


}
