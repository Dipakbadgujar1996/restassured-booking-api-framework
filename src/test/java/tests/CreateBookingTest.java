package tests;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;


import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateBookingTest extends BaseTest {

    @Test
    public void createBooking() {

        setup();

        String requestBody = "{\n" +
                "  \"firstname\": \"Dipak\",\n" +
                "  \"lastname\": \"Badgujar\",\n" +
                "  \"totalprice\": 2500,\n" +
                "  \"depositpaid\": true,\n" +
                "  \"bookingdates\": {\n" +
                "    \"checkin\": \"2026-06-01\",\n" +
                "    \"checkout\": \"2026-06-05\"\n" +
                "  },\n" +
                "  \"additionalneeds\": \"Breakfast\"\n" +
                "}";

        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .body(requestBody)
                .when()
                    .post("/booking");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        int bookingId = response.jsonPath().getInt("bookingid");

        System.out.println("Booking ID: " + bookingId);

        Assert.assertTrue(bookingId > 0);
    }
}