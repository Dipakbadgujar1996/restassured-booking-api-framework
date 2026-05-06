package tests;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;


import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthTest extends BaseTest {

    @Test
    public void generateToken() {

        setup();

        String requestBody = "{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";

        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .body(requestBody)

                .when()
                    .post("/auth");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        String token = response.jsonPath().getString("token");

        System.out.println("Generated Token: " + token);

        Assert.assertNotNull(token);
    }
}