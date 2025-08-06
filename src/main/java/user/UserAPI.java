package user;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserAPI {
    private static final String URL = "https://stellarburgers.nomoreparties.site";
    private static final String CREATE_USER_PATH = "/api/auth/register";
    private static final String LOGIN_USER_PATH = "/api/auth/login";
    private static final String DELETE_USER_PATH = "/api/auth/user";

    public UserAPI() {
        RestAssured.baseURI = URL;
    }

    @Step("Send POST request to /api/auth/register")
    public Response createUserRequest(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(CREATE_USER_PATH);
    }

    @Step("Send POST request to /api/auth/login")
    public Response loginUserRequest(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(LOGIN_USER_PATH);
    }

    @Step("Send DELETE request to /api/auth/user")
    public void deleteUserRequest(User user) {
        String accessToken = loginUserRequest(user).then().extract().path("accessToken");
        if (accessToken != null) {
            given()
                    .header("Authorization", accessToken)
                    .delete(DELETE_USER_PATH);
        } else {
            given().delete(DELETE_USER_PATH);
        }
    }
}