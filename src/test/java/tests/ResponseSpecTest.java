package tests;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import utils.SpecBuilder;

public class ResponseSpecTest {

    @Test
    public void getBookingUsingResponseSpec() {

        Response response =
                given()
                    .spec(SpecBuilder.getRequestSpec())
                .when()
                    .get("/booking/1")
                .then()
                    .spec(SpecBuilder.getResponseSpec(200))
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());
    }
}