package tests;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;


import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateBookingTest extends BaseTest {

    @Test
    public void updateBooking() {

        setup();

        // =========================
        // STEP 1: Generate Token
        // =========================

        String authBody = "{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";

        Response authResponse =

                given()
                    .contentType(ContentType.JSON)
                    .body(authBody)

                .when()
                    .post("/auth");

        String token =
                authResponse.jsonPath().getString("token");

        System.out.println("Token: " + token);

        // =========================
        // STEP 2: Create Booking
        // =========================

        String createBody = "{\n" +
                "  \"firstname\": \"Dipak\",\n" +
                "  \"lastname\": \"Badgujar\",\n" +
                "  \"totalprice\": 3000,\n" +
                "  \"depositpaid\": true,\n" +
                "  \"bookingdates\": {\n" +
                "    \"checkin\": \"2026-06-01\",\n" +
                "    \"checkout\": \"2026-06-05\"\n" +
                "  },\n" +
                "  \"additionalneeds\": \"Breakfast\"\n" +
                "}";

        Response createResponse =

                given()
                    .contentType(ContentType.JSON)
                    .body(createBody)

                .when()
                    .post("/booking");

        int bookingId =
                createResponse.jsonPath().getInt("bookingid");

        System.out.println("Booking ID: " + bookingId);

        // =========================
        // STEP 3: Update Booking
        // =========================

        String updateBody = "{\n" +
                "  \"firstname\": \"UpdatedDipak\",\n" +
                "  \"lastname\": \"UpdatedUser\",\n" +
                "  \"totalprice\": 5000,\n" +
                "  \"depositpaid\": false,\n" +
                "  \"bookingdates\": {\n" +
                "    \"checkin\": \"2026-07-01\",\n" +
                "    \"checkout\": \"2026-07-10\"\n" +
                "  },\n" +
                "  \"additionalneeds\": \"Dinner\"\n" +
                "}";

        Response updateResponse =

                given()
                    .contentType(ContentType.JSON)
                    .cookie("token", token)
                    .body(updateBody)

                .when()
                    .put("/booking/" + bookingId);

        System.out.println(updateResponse.asPrettyString());

        Assert.assertEquals(updateResponse.getStatusCode(), 200);

        // =========================
        // STEP 4: Validate Update
        // =========================

        String updatedFirstName =
                updateResponse.jsonPath().getString("firstname");

        Assert.assertEquals(updatedFirstName, "UpdatedDipak");
    }
}