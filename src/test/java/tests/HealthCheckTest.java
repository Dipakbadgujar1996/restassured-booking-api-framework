package tests;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;


import io.restassured.response.Response;

public class HealthCheckTest extends BaseTest {

    @Test
    public void healthCheck() {

        setup();

        Response response =
                given()
                .when()
                .get("/ping");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 201);
    }
}