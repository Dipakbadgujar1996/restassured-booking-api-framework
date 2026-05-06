package tests;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;

//import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojo.Booking;
import pojo.BookingDates;

public class PojoBookingTest extends BaseTest {

    @Test
    public void createBookingUsingPojo() {

        setup();

        // =========================
        // Create Booking Dates Object
        // =========================

        BookingDates bookingDates = new BookingDates();

        bookingDates.setCheckin("2026-06-01");
        bookingDates.setCheckout("2026-06-10");

        // =========================
        // Create Booking Object
        // =========================

        Booking booking = new Booking();

        booking.setFirstname("Dipak");
        booking.setLastname("Badgujar");
        booking.setTotalprice(7000);
        booking.setDepositpaid(true);
        booking.setBookingdates(bookingDates);
        booking.setAdditionalneeds("Breakfast");

        // =========================
        // Send POST Request
        // =========================

        Response response =

                given()
                    .contentType(ContentType.JSON)
                    .body(booking)

                .when()
                    .post("/booking");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        int bookingId =
                response.jsonPath().getInt("bookingid");

        System.out.println("Booking ID: " + bookingId);

        Assert.assertTrue(bookingId > 0);
    }
}