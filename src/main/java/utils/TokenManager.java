package utils;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class TokenManager {

    public static String getToken() {

        String authBody = "{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";

        Response response =

                given()
                    .contentType(ContentType.JSON)
                    .body(authBody)

                .when()
                    .post("https://restful-booker.herokuapp.com/auth");

        return response.jsonPath().getString("token");
    }
}