package tests;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import utils.SpecBuilder;

public class SpecBuilderTest {

    @Test
    public void healthCheckUsingSpec() {

        Response response =

                given()
                    .spec(SpecBuilder.getRequestSpec())

                .when()
                    .get("/ping");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 201);
    }
}