package tests;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;


import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class BookingFlowTest extends BaseTest {

    @Test
    public void bookingFlowTest() {

        setup();

        // CREATE BOOKING

        String requestBody = "{\n" +
                "  \"firstname\": \"Dipak\",\n" +
                "  \"lastname\": \"Badgujar\",\n" +
                "  \"totalprice\": 5000,\n" +
                "  \"depositpaid\": true,\n" +
                "  \"bookingdates\": {\n" +
                "    \"checkin\": \"2026-06-01\",\n" +
                "    \"checkout\": \"2026-06-07\"\n" +
                "  },\n" +
                "  \"additionalneeds\": \"Lunch\"\n" +
                "}";

        Response createResponse =

                given()
                    .contentType(ContentType.JSON)
                    .body(requestBody)

                .when()
                    .post("/booking");

        Assert.assertEquals(createResponse.getStatusCode(), 200);

        int bookingId =
                createResponse.jsonPath().getInt("bookingid");

        System.out.println("Created Booking ID: " + bookingId);

        // GET SAME BOOKING

        Response getResponse =

                given()

                .when()
                    .get("/booking/" + bookingId);

        System.out.println(getResponse.asPrettyString());

        Assert.assertEquals(getResponse.getStatusCode(), 200);

        String firstName =
                getResponse.jsonPath().getString("firstname");

        Assert.assertEquals(firstName, "Dipak");
    }
}